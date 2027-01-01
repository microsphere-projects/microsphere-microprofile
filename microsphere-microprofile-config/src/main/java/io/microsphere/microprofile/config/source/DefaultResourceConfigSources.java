/*
 * Licensed to the Apache Software Foundation (ASF) under one or more
 * contributor license agreements.  See the NOTICE file distributed with
 * this work for additional information regarding copyright ownership.
 * The ASF licenses this file to You under the Apache License, Version 2.0
 * (the "License"); you may not use this file except in compliance with
 * the License.  You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */
package io.microsphere.microprofile.config.source;

import org.eclipse.microprofile.config.spi.ConfigSource;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Enumeration;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Properties;
import java.util.Set;
import java.util.logging.Logger;

import static java.util.Collections.sort;
import static java.util.Collections.unmodifiableSet;
import static java.util.logging.Logger.getLogger;

/**
 * The default {@link ConfigSource} implementation based on all resource files in the class path
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class DefaultResourceConfigSources implements ConfigSource {

    private static final String CONFIG_FILE_LOCATION = "META-INF/microprofile-config.properties";

    private static final String CONFIG_ORDINAL_PROPERTY_NAME = "config_ordinal";

    private static final Logger LOGGER = getLogger(DefaultResourceConfigSources.class.getName());

    private final List<ConfigSource> configSources = new LinkedList<>();

    public DefaultResourceConfigSources() {
        initializeConfigSources();
    }

    protected void initializeConfigSources() {
        ClassLoader classLoader = getClass().getClassLoader();
        try {

            Enumeration<URL> resources = classLoader.getResources(CONFIG_FILE_LOCATION);

            // the order of resources by class path
            while (resources.hasMoreElements()) {
                URL resource = resources.nextElement();
                if (resource == null) {
                    LOGGER.info("The default config file can't be found in the classpath: " + CONFIG_FILE_LOCATION);
                    return;
                }
                try (InputStream inputStream = resource.openStream()) {
                    Properties properties = new Properties();
                    properties.load(inputStream);
                    String ordinalProperty = properties.getProperty(CONFIG_ORDINAL_PROPERTY_NAME);
                    int ordinal = ordinalProperty == null ? getOrdinal() : Integer.decode(ordinalProperty);
                    MapConfigSource mapConfigSource = new MapConfigSource(resource.toString(), ordinal, properties);
                    configSources.add(mapConfigSource);
                }
            }

            // Sort
            sort(this.configSources, ConfigSourceOrdinalComparator.INSTANCE);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }

    @Override
    public Set<String> getPropertyNames() {
        Set<String> propertyNames = new LinkedHashSet<>();
        // sorted by ordinal
        for (ConfigSource configSource : configSources) {
            Set<String> subPropertyNames = configSource.getPropertyNames();
            for (String subPropertyName : subPropertyNames) {
                if (!propertyNames.contains(subPropertyName)) {
                    propertyNames.add(subPropertyName);
                }
            }
        }
        return unmodifiableSet(propertyNames);
    }

    @Override
    public String getValue(String propertyName) {
        // sorted by ordinal
        String value = null;
        for (ConfigSource configSource : configSources) {
            value = configSource.getValue(propertyName);
            if (value != null) {
                break;
            }
        }
        return value;
    }

    @Override
    public int getOrdinal() {
        return 100;
    }

    @Override
    public String getName() {
        return "Default Config File";
    }
}

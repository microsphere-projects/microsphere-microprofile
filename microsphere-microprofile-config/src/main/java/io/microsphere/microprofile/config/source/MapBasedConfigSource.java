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

import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import static java.util.Collections.unmodifiableMap;

/**
 * The {@link ConfigSource} implementation based on the {@link Map} data structure
 */
public abstract class MapBasedConfigSource implements ConfigSource {

    private final String name;

    private final int ordinal;

    private final Map<String, String> configData;

    protected MapBasedConfigSource(String name, int ordinal) {
        this.name = name;
        this.ordinal = ordinal;
        this.configData = new HashMap<>();
    }

    /**
     * Gets the Map of configuration data
     *
     * @return the immutable Map of configuration data
     */
    public final Map<String, String> getProperties() {
        return unmodifiableMap(getConfigData());
    }

    protected Map<String, String> getConfigData() {
        try {
            if (configData.isEmpty()) {
                prepareConfigData(configData);
            }
        } catch (Throwable cause) {
            throw new IllegalStateException("Failed to prepare the configuration data", cause);
        }
        return configData;
    }

    /**
     * Prepares the configuration data
     *
     * @param configData the Map to store the configuration data
     * @throws Throwable if the configuration data can't be prepared
     */
    protected abstract void prepareConfigData(Map configData) throws Throwable;

    @Override
    public final String getName() {
        return name;
    }

    @Override
    public final int getOrdinal() {
        return ordinal;
    }

    @Override
    public Set<String> getPropertyNames() {
        return configData.keySet();
    }

    @Override
    public String getValue(String propertyName) {
        return getConfigData().get(propertyName);
    }

}

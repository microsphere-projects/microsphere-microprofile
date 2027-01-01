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
package io.microsphere.microprofile.config.source.servlet.initializer;

import io.microsphere.microprofile.config.source.servlet.ServletContextConfigSource;
import io.microsphere.microprofile.config.source.servlet.ServletRequestHeaderConfigSource;
import io.microsphere.microprofile.config.source.servlet.ServletRequestParameterConfigSource;
import org.eclipse.microprofile.config.Config;
import org.eclipse.microprofile.config.spi.ConfigBuilder;
import org.eclipse.microprofile.config.spi.ConfigProviderResolver;

import javax.servlet.ServletContext;
import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;

import static org.eclipse.microprofile.config.spi.ConfigProviderResolver.instance;

/**
 * How to register the current {@link ServletContextListener} implementation
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @see ServletConfigInitializer
 * @since 1.0.0
 */
public class ServletContextConfigInitializer implements ServletContextListener {

    @Override
    public void contextInitialized(ServletContextEvent servletContextEvent) {
        ServletContext servletContext = servletContextEvent.getServletContext();
        // Get the current ClassLoader
        ClassLoader classLoader = servletContext.getClassLoader();
        ConfigProviderResolver configProviderResolver = instance();
        ConfigBuilder configBuilder = configProviderResolver.getBuilder();
        // Configure the ClassLoader
        configBuilder.forClassLoader(classLoader);
        // Add the default (built-in and static) config sources
        configBuilder.addDefaultSources();
        // Add the discovered (dynamic) config sources
        configBuilder.addDiscoveredSources();
        // Add the discovered converters
        configBuilder.addDiscoveredConverters();
        // Add the extended config sources based on the Servlet engine
        addServletContextConfigSource(servletContext, configBuilder);
        addServletRequestParameterConfigSource(configBuilder);
        addServletRequestHeaderConfigSource(configBuilder);
        // TODO: Add the dynamic config source (DynamicServletConfigSource)

        if (!isServlet3orAbove(servletContext)) { // Below Servlet 3
            addDynamicServletConfigSource(configBuilder);
        }

        // Build the Config
        Config config = configBuilder.build();
        // Register the Config associated with the current ClassLoader
        configProviderResolver.registerConfig(config, classLoader);
    }

    private boolean isServlet3orAbove(ServletContext servletContext) {
        return servletContext.getMajorVersion() >= 3;
    }

    private void addServletContextConfigSource(ServletContext servletContext, ConfigBuilder configBuilder) {
        ServletContextConfigSource configSource = new ServletContextConfigSource(servletContext);
        configBuilder.withSources(configSource);
    }

    private void addServletRequestParameterConfigSource(ConfigBuilder configBuilder) {
        ServletRequestParameterConfigSource configSource = new ServletRequestParameterConfigSource();
        configBuilder.withSources(configSource);
    }

    private void addServletRequestHeaderConfigSource(ConfigBuilder configBuilder) {
        ServletRequestHeaderConfigSource configSource = new ServletRequestHeaderConfigSource();
        configBuilder.withSources(configSource);
    }

    private void addDynamicServletConfigSource(ConfigBuilder configBuilder) {

    }

    @Override
    public void contextDestroyed(ServletContextEvent servletContextEvent) {
//        ServletContext servletContext = servletContextEvent.getServletContext();
//        ClassLoader classLoader = servletContext.getClassLoader();
//        ConfigProviderResolver configProviderResolver = instance();
//        Config config = configProviderResolver.getConfig(classLoader);
    }
}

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
package io.microsphere.rest.client;

import javax.ws.rs.client.Invocation;
import javax.ws.rs.client.WebTarget;
import javax.ws.rs.core.Configuration;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.UriBuilder;
import java.net.URI;
import java.util.Map;

/**
 * The immutable {@link WebTarget} implementation
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class ImmutableWebTarget implements WebTarget {

    private final UriBuilder uriBuilder;

    public ImmutableWebTarget(UriBuilder uriBuilder) {
        // Clone the UriBuilder to keep this WebTarget immutable
        this.uriBuilder = uriBuilder.clone();
    }

    @Override
    public URI getUri() {
        return uriBuilder.build();
    }

    @Override
    public UriBuilder getUriBuilder() {
        return uriBuilder;
    }

    protected ImmutableWebTarget newWebTarget() {
        return new ImmutableWebTarget(this.uriBuilder);
    }

    @Override
    public WebTarget path(String path) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.path(path);
        return target;
    }

    @Override
    public WebTarget resolveTemplate(String name, Object value) {
        return resolveTemplate(name, value, false);
    }

    @Override
    public WebTarget resolveTemplate(String name, Object value, boolean encodeSlashInPath) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.resolveTemplate(name, value, encodeSlashInPath);
        return target;
    }

    @Override
    public WebTarget resolveTemplateFromEncoded(String name, Object value) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.resolveTemplateFromEncoded(name, value);
        return target;
    }

    @Override
    public WebTarget resolveTemplates(Map<String, Object> templateValues) {
        return resolveTemplates(templateValues, false);
    }

    @Override
    public WebTarget resolveTemplates(Map<String, Object> templateValues, boolean encodeSlashInPath) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.resolveTemplates(templateValues, encodeSlashInPath);
        return target;
    }

    @Override
    public WebTarget resolveTemplatesFromEncoded(Map<String, Object> templateValues) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.resolveTemplatesFromEncoded(templateValues);
        return target;
    }

    @Override
    public WebTarget matrixParam(String name, Object... values) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.matrixParam(name, values);
        return target;
    }

    @Override
    public WebTarget queryParam(String name, Object... values) {
        ImmutableWebTarget target = newWebTarget();
        target.uriBuilder.queryParam(name, values);
        return target;
    }

    @Override
    public Invocation.Builder request() {
        return new DefaultInvocationBuilder(uriBuilder);
    }

    @Override
    public Invocation.Builder request(String... acceptedResponseTypes) {
        return request().accept(acceptedResponseTypes);
    }

    @Override
    public Invocation.Builder request(MediaType... acceptedResponseTypes) {
        return request().accept(acceptedResponseTypes);
    }

    @Override
    public Configuration getConfiguration() {
        return null;
    }

    @Override
    public WebTarget property(String name, Object value) {
        return null;
    }

    @Override
    public WebTarget register(Class<?> componentClass) {
        return null;
    }

    @Override
    public WebTarget register(Class<?> componentClass, int priority) {
        return null;
    }

    @Override
    public WebTarget register(Class<?> componentClass, Class<?>... contracts) {
        return null;
    }

    @Override
    public WebTarget register(Class<?> componentClass, Map<Class<?>, Integer> contracts) {
        return null;
    }

    @Override
    public WebTarget register(Object component) {
        return null;
    }

    @Override
    public WebTarget register(Object component, int priority) {
        return null;
    }

    @Override
    public WebTarget register(Object component, Class<?>... contracts) {
        return null;
    }

    @Override
    public WebTarget register(Object component, Map<Class<?>, Integer> contracts) {
        return null;
    }
}

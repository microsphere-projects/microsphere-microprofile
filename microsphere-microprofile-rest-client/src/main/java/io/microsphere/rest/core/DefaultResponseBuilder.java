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
package io.microsphere.rest.core;

import javax.ws.rs.core.*;
import java.lang.annotation.Annotation;
import java.net.URI;
import java.util.*;

import static java.net.URI.create;
import static java.util.Arrays.asList;

/**
 * The default {@link javax.ws.rs.core.Response.ResponseBuilder} implementation
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class DefaultResponseBuilder extends Response.ResponseBuilder {

    private int status;

    private Object entity;

    private Annotation[] annotations;

    private Set<String> allowedMethods;

    private CacheControl cacheControl;

    private String encoding;

    private MultivaluedMap<String, Object> headers = new MultivaluedHashMap<>();

    private Locale locale;

    private MediaType mediaType;

    private List<Variant> variants = new LinkedList<>();

    private URI contentLocation;

    private List<NewCookie> newCookies = new LinkedList<>();

    private Date expires;

    private Date lastModified;

    private URI location;

    private EntityTag entityTag;

    private List<Link> links = new LinkedList<>();

    @Override
    public Response build() {
        return null;
    }

    public DefaultResponseBuilder() {
    }

    protected DefaultResponseBuilder(DefaultResponseBuilder other) {
        this.status = other.status;
        this.entity = other.entity;
        this.annotations = other.annotations;
        this.allowedMethods = other.allowedMethods;
        this.cacheControl = other.cacheControl;
        this.encoding = other.encoding;
        this.headers.putAll(other.headers);
        this.locale = other.locale;
        this.mediaType = other.mediaType;
        this.variants.addAll(other.variants);
        this.contentLocation = other.contentLocation;
        this.newCookies.addAll(other.newCookies);
        this.expires = other.expires;
        this.lastModified = other.lastModified;
        this.location = other.location;
        this.entityTag = other.entityTag;
        this.links.addAll(other.links);
    }

    @Override
    public Response.ResponseBuilder clone() {
        return new DefaultResponseBuilder(this);
    }

    @Override
    public Response.ResponseBuilder status(int status) {
        this.status = status;
        return this;
    }

    @Override
    public Response.ResponseBuilder entity(Object entity) {
        this.entity = entity;
        return this;
    }

    @Override
    public Response.ResponseBuilder entity(Object entity, Annotation[] annotations) {
        this.entity = entity;
        this.annotations = annotations;
        return this;
    }

    @Override
    public Response.ResponseBuilder allow(String... methods) {
        return allow(methods == null ? null : new LinkedHashSet<>(asList(methods)));
    }

    @Override
    public Response.ResponseBuilder allow(Set<String> methods) {
        this.allowedMethods.clear();
        if (methods != null) {
            this.allowedMethods.addAll(methods);
        }
        return this;
    }

    @Override
    public Response.ResponseBuilder cacheControl(CacheControl cacheControl) {
        this.cacheControl = cacheControl;
        return this;
    }

    @Override
    public Response.ResponseBuilder encoding(String encoding) {
        this.encoding = encoding;
        return this;
    }

    @Override
    public Response.ResponseBuilder header(String name, Object value) {
        headers.add(name, value);
        return this;
    }

    @Override
    public Response.ResponseBuilder replaceAll(MultivaluedMap<String, Object> headers) {
        this.headers.clear();
        this.headers.putAll(headers);
        return this;
    }

    @Override
    public Response.ResponseBuilder language(String language) {
        return language(Locale.forLanguageTag(language));
    }

    @Override
    public Response.ResponseBuilder language(Locale language) {
        this.locale = language;
        return this;
    }

    @Override
    public Response.ResponseBuilder type(String type) {
        return type(MediaType.valueOf(type));
    }

    @Override
    public Response.ResponseBuilder type(MediaType type) {
        this.mediaType = type;
        return this;
    }

    @Override
    public Response.ResponseBuilder variant(Variant variant) {
        return variants(variant);
    }

    @Override
    public Response.ResponseBuilder contentLocation(URI location) {
        this.contentLocation = location;
        return this;
    }

    @Override
    public Response.ResponseBuilder cookie(NewCookie... cookies) {
        this.newCookies.addAll(asList(cookies));
        return this;
    }

    @Override
    public Response.ResponseBuilder expires(Date expires) {
        this.expires = expires;
        return this;
    }

    @Override
    public Response.ResponseBuilder lastModified(Date lastModified) {
        this.lastModified = lastModified;
        return this;
    }

    @Override
    public Response.ResponseBuilder location(URI location) {
        this.location = location;
        return this;
    }

    @Override
    public Response.ResponseBuilder tag(String tag) {
        return tag(EntityTag.valueOf(tag));
    }

    @Override
    public Response.ResponseBuilder tag(EntityTag tag) {
        this.entityTag = tag;
        return this;
    }

    @Override
    public Response.ResponseBuilder variants(Variant... variants) {
        return variants(asList(variants));
    }

    @Override
    public Response.ResponseBuilder variants(List<Variant> variants) {
        this.variants.addAll(variants);
        return this;
    }

    @Override
    public Response.ResponseBuilder link(URI uri, String rel) {
        return links(Link.fromUri(uri).rel(rel).build());
    }

    @Override
    public Response.ResponseBuilder link(String uri, String rel) {
        return link(create(uri), rel);
    }

    @Override
    public Response.ResponseBuilder links(Link... links) {
        this.links.addAll(asList(links));
        return this;
    }
}

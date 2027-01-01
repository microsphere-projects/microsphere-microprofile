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
package io.microsphere.microprofile.rest;

import org.eclipse.microprofile.faulttolerance.Retry;
import org.eclipse.microprofile.faulttolerance.Timeout;

import javax.annotation.Priority;
import javax.interceptor.Interceptor;
import javax.interceptor.Interceptors;
import javax.interceptor.InvocationContext;
import javax.ws.rs.DefaultValue;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

import static java.util.concurrent.Executors.newSingleThreadExecutor;
import static org.eclipse.microprofile.rest.client.RestClientBuilder.newBuilder;

/**
 * {@link DefaultRestClientBuilder} Test
 *
 * @author <a href="mailto:mercyblitz@gmail.com">Mercy</a>
 * @since 1.0.0
 */
public class DefaultRestClientBuilderTest {

    public static void main(String[] args) throws MalformedURLException {
//        HellWorld hellWorld = newBuilder()
//                .baseUrl(new URL("http://127.0.0.1:8080"))
//                .build(HellWorld.class);
//
//        // URI -> http://127.0.0.1:8080/hello/world
//
//        // Java dynamic proxy
//        System.out.println(hellWorld.helloWorld());

        EchoService echoService = newBuilder()
                .baseUrl(new URL("http://127.0.0.1:8080"))
                .build(EchoService.class);

        System.out.println(echoService.echo("2021"));
    }
}

@Priority(1)
@Interceptor
class RetryInterceptor {

    public void execute(InvocationContext invocationContext) {

    }
}

@Priority(2)
@Interceptor
class TimeoutInterceptor {

    public void execute(InvocationContext invocationContext) {

        Map<String, Object> context = invocationContext.getContextData();
        Long value = (Long) context.get("value");
        ChronoUnit unit = (ChronoUnit) context.get("unit");
        Duration duration = unit.getDuration();

        ExecutorService service = newSingleThreadExecutor();

        // Execute asynchronously
        Future<Object> future = service.submit(invocationContext::proceed);

        try {
            future.get(value, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            // The thread state is incorrect
        } catch (ExecutionException e) {
            // The target method threw an exception
        } catch (TimeoutException e) {
            // Try to compensate or retry
        }

    }
}

@Path("/hello")
interface HellWorld {

    @GET
    @Path("/world")
    String helloWorld();
}

@Interceptors({TimeoutInterceptor.class, RetryInterceptor.class})
interface EchoService {

    @GET
    @Path("/echo/{message}")
    @Timeout(500)
    @Retry(retryOn = Exception.class)
    String echo(@PathParam("message") @DefaultValue("test") String message);
    // Before Java 8, the parameter names of interface methods cannot be obtained
    // Java 8+, they can be stored in bytecode with the -parameters compiler option

}

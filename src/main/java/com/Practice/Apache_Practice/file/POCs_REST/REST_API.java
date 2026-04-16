package com.Practice.Apache_Practice.file.POCs_REST;

import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.http.base.HttpOperationFailedException;
import org.springframework.stereotype.Component;

//@Component
public class REST_API extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        onException(HttpOperationFailedException.class)
            .handled(true)
            .log("HTTP error occurred: ${exception.message}")
            .to("file:files/output_Rest?fileName=error.txt");

        from("timer://restApiTimer?period=30000")
            .routeId("restApiCallRoute")
            .setHeader("CamelHttpMethod", constant("GET"))
            .to("http://localhost:8086/")
            .convertBodyTo(String.class)
            .log("Received response: ${body}")
            .to("file:files/output_Rest?fileName=response.txt");
    }
}
//------------------------------------------------------------------------------------------------------------------------
//package com.Practice.Apache_Practice.file.POCs_REST;
//
//import org.apache.camel.builder.RouteBuilder;
//import org.springframework.stereotype.Component;
//
////@Component
//public class REST_API extends RouteBuilder {
//
//    @Override
//    public void configure() throws Exception {
//
//        onException(Exception.class)
//            .maximumRedeliveries(3)
//            .redeliveryDelay(2000)
//            //.retryAttemptedLogLevel(org.apache.camel.LoggingLevel.WARN) // Log each retry
//            .log("Exception occurred, retrying...")
//            .handled(true)
//            .process(exchange -> {
//                System.out.println("All retries failed. Terminating.");
//                System.exit(1);
//            });
//
//        from("timer://restApiTimer?period=2000")
//            .routeId("restApiCallRoute")
//            .setHeader("CamelHttpMethod", constant("GET"))
//            .to("http://localhost:8081/")
//            .convertBodyTo(String.class)
//            .log("Received response: ${body}")
//            .to("file://output?fileName=response.json");
//    }
//}

//max redelivery delay
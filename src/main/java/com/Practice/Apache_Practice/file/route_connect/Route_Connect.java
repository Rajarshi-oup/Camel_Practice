package com.Practice.Apache_Practice.file.route_connect;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class Route_Connect extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // Global error handling
        onException(Exception.class)
            .log("Error occurred: ${exception.message}")
            .handled(true)
            .to("file:data/error?fileName=error.txt");

        // Route 1: Read file from input directory
        from("file:files/input?fileName=hello.txt&noop=true") 
            .log("Picked file: ${header.CamelFileName}")
            .to("direct:processFile_upper");

        // Route 2: Convert to uppercase and write to output directory
        from("direct:processFile_upper")
        .convertBodyTo(String.class)
        .log("Original content: ${body}")
        .transform(simple("${body.toUpperCase()}")) 
        .log("Uppercase content: ${body}")
        .to("file:data/output?fileName=${header.CamelFileName}");
    }
}

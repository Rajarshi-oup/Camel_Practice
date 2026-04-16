
//Camel Code to accepts the inputs from the file component and 
//implements separate processor class to update the input data and send it to different files. 
package com.Practice.Apache_Practice.file.POCs_Processor;

import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;

public class POCs_Route extends RouteBuilder {
    @Override
    public void configure() throws Exception {

        // Exception handling with logging
        onException(IllegalArgumentException.class)
            .handled(true)
            .log(LoggingLevel.WARN, "IllegalArgumentException caught. Routing to blank folder: ${file:name}")
            .to("file:files\\blank");

        // Main route
        from("file:files\\input?noop=true")
            .log(LoggingLevel.INFO, "File picked up: ${file:name}")
            .process(new POCs_Processor())
            .log(LoggingLevel.INFO, "Processing completed for file: ${file:name}")
            .to("file:files\\output-processor")
            .log(LoggingLevel.INFO, "File moved to output-processor: ${file:name}");
    }
}

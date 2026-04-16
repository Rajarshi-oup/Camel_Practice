package com.Practice.Apache_Practice.file.IDOC_TO_XML;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component

public class IDOC_TO_XML extends RouteBuilder {
    @Override
    public void configure() throws Exception {

        from("file:files/idoc?noop=true")
            .routeId("idoc-to-xml-route")
            .log("Received IDoc data: ${body}")
            .process(new IDOC_TO_XML_PROCESSOR()) // External processor
            .to("file:output/xml")
            .log("${body}")
            .log("Converted IDoc to XML and saved.");
    }
}
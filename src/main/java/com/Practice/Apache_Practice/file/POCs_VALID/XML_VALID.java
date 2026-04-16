//package com.Practice.Apache_Practice.file.POCs_VALID;
//
//import org.apache.camel.builder.RouteBuilder;
//import org.springframework.stereotype.Component;
//
//@Component
//public class XML_VALID extends RouteBuilder {
//
//    @Override
//    public void configure() throws Exception {
//
//    	// Handle validation errors
//    	        onException(org.apache.camel.ValidationException.class)
//    	            .handled(true)
//    	            .log("Validation failed for file: ${file:name}")
//    	            .to("file:files/invalid")
//    	        .to("file:files/output_invalid");
//
//    	        // Main route
//    	        from("file:files/input?noop=true")
//    	            .log("Received file: ${file:name}")
//    	            .to("validator:schemas/person.xsd") // Validate against XSD
//    	            .log("Validation successful for file: ${file:name}")
//    	            .to("file:files/output_valid");
//    	    }
//    	}



package com.Practice.Apache_Practice.file.POCs_VALID;

import org.apache.camel.ValidationException;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class XML_VALID extends RouteBuilder {

    @Override
    public void configure() throws Exception {

        // Handle validation errors
        onException(ValidationException.class)
            .handled(true)
            .log("Validation failed for file: ${file:name}")
            .to("file:files/invalid")
            .to("file:files/output_invalid");

        // Main route
        from("file:files/json_input?noop=true")
            .routeId("JsonToXmlValidationRoute")
            .log("Received JSON file: ${file:name}")
            .unmarshal().json() 
            .marshal().jacksonXml(true) 
            .convertBodyTo(String.class) 
            .log("Converted XML:\n${body}") 
            .to("validator:schemas/person.xsd") 
            .log("Validation successful for file: ${file:name}")
            .to("file:files/output_valid_XML"); 
    }
}

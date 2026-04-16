
//Camel Code to accepts the inputs from the file component and 
//implements separate processor class to update the input data and send it to different files. 
package com.Practice.Apache_Practice.file.POCs_Processor;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;

public class POCs_Processor implements Processor {
    @Override
    public void process(Exchange exchange) throws Exception {
        String originalBody = exchange.getIn().getBody(String.class);

        if (originalBody == null || originalBody.trim().isEmpty()) {
                  throw new IllegalArgumentException("File is blank");//check whether the file is blank or not 
              }

        // Modify the content as needed
        String updatedBody = originalBody.toUpperCase(); // Example transformation

        exchange.getIn().setBody(updatedBody);
    }
}
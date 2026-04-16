package com.Practice.Apache_Practice.file.day1.javaDSL;
import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;

public class JAVADSL_FILE {
    public static void main(String[] args) throws Exception {
        CamelContext context = new DefaultCamelContext();

        context.addRoutes(new RouteBuilder() {
            @Override
            public void configure() {
                from("file:files/input?noop=true")
                .log("file transfered")
                    .to("file:files/output_JAVA_DSL");
            }
        });

        context.start();
        Thread.sleep(5000); // Let the route run for 5 seconds
        context.stop();
    }
}



//----------------------------------------------------------------------------------------------------------------------------

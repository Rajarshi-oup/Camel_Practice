package com.Practice.Apache_Practice.file.day2.javaDSL;

import org.apache.camel.CamelContext;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;

public class Try_CatchRoute_Day2 {

    public static void main(String[] args) throws Exception {
        CamelContext context = new DefaultCamelContext();

        context.addRoutes(new RouteBuilder() {
            @Override
            public void configure() {
                from("direct:start")
                    .doTry()
                        .process(exchange -> {
                            String body = exchange.getIn().getBody(String.class);
                            if (body.contains("fail")) {
                                throw new IllegalArgumentException("Forced failure");
                            }
                        })
                        .setBody(simple("Success"))
                    .doCatch(IllegalArgumentException.class)
                        .setBody(simple("Caught IllegalArgumentException"))
                    .doCatch(Exception.class)
                        .setBody(simple("Caught General Exception"))
                    .doFinally()
                        .log("Finally block executed")
                    .end();
            }
        });

        context.start();

        ProducerTemplate template = context.createProducerTemplate();

        // Test with success input
        String result1 = template.requestBody("direct:start", "hello", String.class);
        System.out.println("Result 1: " + result1);

        // Test with failure input
        String result2 = template.requestBody("direct:start", "fail", String.class);
        System.out.println("Result 2: " + result2);

        context.stop();
    }
}

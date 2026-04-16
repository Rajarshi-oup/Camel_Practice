package com.Practice.Apache_Practice.file;
import org.apache.camel.CamelContext;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;

public class Multicast {
    public static void main(String[] args) throws Exception {
        CamelContext context = new DefaultCamelContext();

        context.addRoutes(new RouteBuilder() {
            @Override
            public void configure() {
                from("file:files/input?noop=true")
                    .multicast()
                    .to("direct:route1", "direct:route2");

                from("direct:route1")
                    .process(exchange -> {
                        String body = exchange.getIn().getBody(String.class);
                        exchange.getMessage().setBody("Route1 processed: " + body.toLowerCase());
                    })
                    .to("log:route1");

                from("direct:route2")
                    .process(exchange -> {
                        String body = exchange.getIn().getBody(String.class);
                        exchange.getMessage().setBody("Route2 processed: " + body.toUpperCase());
                    })
                    .to("log:route2");
            }
        });

        context.start();
        Thread.sleep(5000);
        context.stop();
    }
}
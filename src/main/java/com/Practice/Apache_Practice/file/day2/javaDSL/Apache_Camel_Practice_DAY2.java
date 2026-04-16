package com.Practice.Apache_Practice.file.day2.javaDSL;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;
//@Component
public class Apache_Camel_Practice_DAY2 extends RouteBuilder { 
    @Override
    public void configure() throws Exception {
//    	from("file:files\\input?noop=true")
//        .routeId("FileProcessingRoute")
//        .convertBodyTo(String.class)
//        .log("First log: ${body}")
//        .wireTap("direct:logCopy")
//        .process(exchange -> {
//            String body = exchange.getIn().getBody(String.class);
//            exchange.getIn().setBody(body +" | Uppercase:" + body.toUpperCase());
//        })
//        .setHeader("CamelFileName", simple("processed.txt"))
//        .setBody(simple("Processed: ${body}"))
//        .to("file:files\\output");
// 
//    from("direct:logCopy")
//   // .routeId("AuditRoute")
//        .log("Wiretapped message: ${body}");
    	
    	
//    	from("direct:start")
//        .doTry()
//            .log("Trying to process message: ${body}")
//            .process(exchange -> {
//                String body = exchange.getIn().getBody(String.class);
//                if (body.contains("fail")) {
//                    throw new IllegalArgumentException("Forced failure");
//                }
//            })
//            .log("Processing completed successfully")
//        .doCatch(IllegalArgumentException.class)
//            .log("Caught IllegalArgumentException: ${exception.message}")
//            .setBody(simple("Error handled: ${exception.message}"))
//        .doCatch(Exception.class)
//            .log("Caught general exception: ${exception.message}")
//            .setBody(simple("General error handled: ${exception.message}"))
//        .doFinally()
//            .log("Finally block executed")
//        .end();
    }
    
}
 
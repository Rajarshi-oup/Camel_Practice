package com.Practice.Apache_Practice.file.day2.javaDSL;

import org.apache.camel.CamelContext;
import org.apache.camel.ProducerTemplate;
import org.apache.camel.builder.RouteBuilder;
import org.apache.camel.impl.DefaultCamelContext;
import org.springframework.stereotype.Component;
//---------------------------------------------------------------------------------------------------------------------------
//@Component
//public class ContentBasedRouter extends RouteBuilder {
//    @Override
//    public void configure() throws Exception {
//        from("file:files//input?noop=true")
//            .choice()
//                .when(header("CamelFileName").endsWith(".xml"))
//                    .to("file:files//output1")
//                .when(header("CamelFileName").endsWith(".txt"))
//                    .to("file:files//output")
//                .otherwise()
//                    .to("file:files//output2");
//    }
//}
//-----------------------------------------------------------------------------------------
//@Component
//public class ContentBasedRouter extends RouteBuilder {
//    @Override
//    public void configure() throws Exception {
//        from("file:files\\input?fileName=hello.txt&noop=true")
//        .log("File Picked")
//            .routeId("split")
//            .split(body().tokenize(" "))
//            .to("file:files\\output_split?fileName=split-${header.CamelSplitIndex}.txt");
//    }
//}
//--------------------------------------------------------------------------------------------------------
//@Component
//public class ContentBasedRouter extends RouteBuilder {
//    @Override
//    public void configure() throws Exception {
//        from("file:files\\input?noop=true")
//            .routeId("parallelProcessingRoute")
//            .split(body().tokenize(" "))
//            .parallelProcessing()
//            .log("Processing line: ${body}")
//            .to("file:files\\output_parallel?fileName=output-${header.CamelSplitIndex}.txt");
//    }
//}

//-------------------------------------------------------------------------------------------------------------
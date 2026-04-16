package com.Practice.Apache_Practice.file.POCs_Marshall_Unmarshall;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

//@Component
public class Marshall_Unmarshall extends RouteBuilder {
    @Override
    public void configure() throws Exception {
//        from("file:files/input?fileName=sample_persons.xml&noop=true") 
//            .log("Marshall_Unmarshall start")
//            .log("Original XML content: ${body}")
//            .unmarshal().jacksonXml() // Convert XML to Java object
//            .marshal().json()         // Convert Java object to JSON
//            .log("Converted JSON content: ${body}")
//            .to("file:files/output_Marshall_Unmarshall");
//--------------------------------------------------------------------------------------------------------------------------
//      from("file:files/input?fileName=basic-data.csv&noop=true") 
//      .log("Marshall_Unmarshall start")
//      //.log("Original XML content: ${body}")
//      .unmarshal().csv() // Convert csv to Java object
//      .marshal().json()         // Convert Java object to JSON
//      //.log("Converted JSON content: ${body}")
//      .to("file:files/output_Marshall_Unmarshall_csv_to_json?fileName=basic-data.json")
//      .log("Marshall Unmarshall End");
//---------------------------------------------------------------------------------------------------------------------
    	from("file:files/input?fileName=basic-data.json&noop=true") 
        .log("Marshall_Unmarshall start")
        .log("Original json content: ${body}")
        .unmarshal().json() // Convert JSON to Java object
        .marshal().csv()         // Convert Java object to CSV
        .log("Converted JSON content: ${body}")
        .to("file:files/output_Marshall_Unmarshall_json_to_csv?fileName=basic-data.csv")
        .log("Marshall Unmarshall End");
    	
    }
}
package com.Practice.Apache_Practice.file.POCs_Processor.Marshall_Unmarshall;

import org.apache.camel.builder.RouteBuilder;

public class Marshall_Route extends RouteBuilder {
    @Override
    public void configure() throws Exception {
        from("file:files/input?fileName=basic-data.csv&noop=true")
            .unmarshal().csv() // Convert CSV to List<List<String>>
            .process(new Marshall_Processor()) // Validate rows
            .log("Validation completed. Valid rows will be converted to JSON.")
            .marshal().json() // Convert valid rows to JSON
            .log("Marshall Done")
            .to("file:files/output_Marshall_Unmarshall_csv_to_json?fileName=basic-data.json");
    }
}
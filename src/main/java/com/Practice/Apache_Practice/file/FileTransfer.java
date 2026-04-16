package com.Practice.Apache_Practice.file;

import java.time.LocalTime;

import org.apache.camel.builder.RouteBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

//@Component

public class FileTransfer  extends RouteBuilder{
	@Autowired
	private GetCurrentTimeBean getCurrentTimeBean; 

	@Override
	public void configure() throws Exception {
		// TODO Auto-generated method stub
		//-----------------------------------------------------------------------------------------------------------
//		from("file:files/input?noop=true")
//	    .log("Original XML content: ${body}")
//	    .unmarshal().jacksonXml() // Convert XML to Java object
//	    .marshal().json()         // Convert Java object to JSON
//	    .log("Converted JSON content: ${body}")
//	    .to("file:files/output");
		//------------------------------------------------------------------------------------------------------------
//		from("file:files/input?noop=true&include=.*\\.xml")
//	    .log("Original XML content: ${body}")
//	    .unmarshal().jacksonXml()
//	    .marshal().json()
//	    .log("Converted JSON content: ${body}")
//	    .to("file:files/output?fileName=${file:name.noext}.json");
		//-------------------------------------------------------------------------------------------------------------
//		from("file:files/input?noop=true")
//	    .log("File content: ${body}")
//	    .to("file:files/output");
		//-------------------------------------------------------------------------------------------------------------
//		
	from("timer:first-timer?period=1000")
		.transform().constant("")
	    .setBody(constant("Hello Everyone"))
	    .log("${body}")
	.bean(getCurrentTimeBean)
	.log("${body}");//Time now is2021-01-18T18:32:19.660244
		//--------------------------------------------------------------------------------------------------------------


//		 // Example 1: Expose an HTTP endpoint
//		from("undertow:http://0.0.0.0:8080/hello")
//		            .setBody(constant("Hello from Camel!"));

//		        // Example 2: Periodically fetch data from an external API
//		        from("timer://fetchData?period=1000") // every 60 seconds
//		            .to("https://jsonplaceholder.typicode.com/todos/1") // make HTTPS GET request
//		            .to("log:response"); // log the response
//---------------------------------------------------------------------------------------------------------------------------
	}

}
//@Component
//class GetCurrentTimeBean{
//	public String getCurrentTime() {
//		return "Time is now "+LocalDateTime.now();
//	}
//}
@Component
    class GetCurrentTimeBean {

    public String getMinuteAndSecond() {
        LocalTime now = LocalTime.now();
        int minute = now.getMinute();
        int second = now.getSecond();
        return String.format("Current Time: %02d:%02d", minute, second);
    }
}

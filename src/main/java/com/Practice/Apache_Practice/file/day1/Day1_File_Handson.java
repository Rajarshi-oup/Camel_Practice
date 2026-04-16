package com.Practice.Apache_Practice.file.day1;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;
@Component
public class Day1_File_Handson extends RouteBuilder {
	@Override
	public void configure() {
	from("file:C:\\Users\\2438797\\OneDrive - Cognizant\\Desktop\\Ingram_15th\\15?delete=true")
	.log("Noop Done")
	.to("file:C:\\\\Users\\\\2438797\\\\OneDrive - Cognizant\\\\Desktop\\\\Ingram_15th\\\\15output?fileName=Ingram.txt&fileExist=Append&readLock=changed");
//-------------------------------------------------------------------------------------------------------
	//Delete
//	from("file:files/input_delete?delete=true")
//		.log("Delete Done")
//    .to("file:files/output_delete");
////-------------------------------------------------------------------------------------------------------
//	//move after processing 
//	from("file:files/input_move?move=processed")
//		.log("Move Done")
//    .to("file:files/output_processed");
////--------------------------------------------------------------------------------------------------------
//	//include specific files
//	from("file:files/input?include=.*\\.txt&noop=true")
//	.log("Include Done")
//    .to("file:files/output_include_txt");
////------------------------------------------------------------------------------------------------------------
//	//exclude specific files
//	from("file:files/input?exclude=.*\\.txt&noop=true")
//	.log("Exclude Done")
//    .to("file:files/output_exclude_txt");
////--------------------------------------------------------------------------------------------------------------
//	//readlock
//	from("file:files/input?fileName=hello.txt&readLock=changed&noop=true&readLockCheckInterval=5000")
//	.log("Start Processing")
//    .to("file:files/output_readlock");
//------------------------------------------------------------------------------------------------------------
	//idempotent: prevent reading of same files multiple times. 
//	from("file:files/input?idempotent=true&noop=true")
//    .log("Processing unique file: ${file:name}")
//    .to("file:files/output_idempotent");
//-----------------------------------------------------------------------------------------------------------
	//donefilename
//	from("file:files/input?fileName=basic-data.csv&doneFileName=Hi.txt&noop=true")
//    .log("Processing file after done file detected: ${file:name}")
//    .to("file:files/output_data_done");
//------------------------------------------------------------------------------------------------------------------
	//delay
//	from("file:files/input?delay=5000&noop=true&idempotent=false")
//    .log("Polling every 5 seconds for files: ${file:name}")
//    .to("file:files/output_delay");
//------------------------------------------------------------------------------------------------------------------------------
	//Charset
//	from("file:files/input?fileName=hello.txt&charset=UTF-8&noop=true")
//    .log("Reading file with UTF-8 encoding: ${file:name}")
//    .to("file:files/output_charset");
//--------------------------------------------------------------------------------------------
	//wiretap
//	 from("file:files/input?noop=true")
//	            .routeId("mainRoute")
//	            .wireTap("direct:logTap") // sends a copy of the message
//	            .to("file:files/output_WireTap");
//
//	        from("direct:logTap")
//	            .routeId("tapRoute")
//	            .log("WireTap received: ${body}")
//	            .to("file:files/tapOutput"); // optional: save tapped message
//---------------------------------------------------------------------------------------------------------------------------------

}
}


//Camel Code to accepts the inputs from the file component and 
//implements separate processor class to update the input data and send it to different files. 
package com.Practice.Apache_Practice.file.POCs_Processor.Marshall_Unmarshall;

import org.apache.camel.main.Main;

public class Marshall {
    public static void main(String[] args) throws Exception {
        Main main = new Main();
        main.configure().addRoutesBuilder(new Marshall_Route());
        main.run(args);
    }
}
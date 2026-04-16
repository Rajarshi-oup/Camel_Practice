package com.Practice.Apache_Practice.file.IDOC_TO_XML;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;

public class IDOC_TO_XML_PROCESSOR implements Processor {

    @Override
    public void process(Exchange exchange) throws Exception {
        String idocData = exchange.getIn().getBody(String.class);
        StringBuilder xmlBuilder = new StringBuilder();

        xmlBuilder.append("<IDOC>\n");

        String[] lines = idocData.split("\\r?\\n");
        for (String line : lines) {
            String[] parts = line.trim().split("\\s+");
            if (parts.length == 0) continue;

            String segment = parts[0];
            xmlBuilder.append("  <").append(segment).append(">\n");

            for (int i = 1; i < parts.length; i++) {
                xmlBuilder.append("    <FIELD").append(i).append(">")
                          .append(parts[i])
                          .append("</FIELD").append(i).append(">\n");
            }

            xmlBuilder.append("  </").append(segment).append(">\n");
        }

        xmlBuilder.append("</IDOC>");

        exchange.getIn().setBody(xmlBuilder.toString());
    }
}

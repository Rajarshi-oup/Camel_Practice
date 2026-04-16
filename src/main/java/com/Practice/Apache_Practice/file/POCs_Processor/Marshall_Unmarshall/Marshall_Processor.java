package com.Practice.Apache_Practice.file.POCs_Processor.Marshall_Unmarshall;

import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.*;

public class Marshall_Processor implements Processor {
    private static final Logger LOG = LoggerFactory.getLogger(Marshall_Processor.class);

    @Override
    public void process(Exchange exchange) throws Exception {
        List<List<String>> rows = exchange.getIn().getBody(List.class);
        List<Map<String, String>> validData = new ArrayList<>();
        StringBuilder invalidRows = new StringBuilder();

        // Extract header
        List<String> header = rows.get(0);

        for (int i = 1; i < rows.size(); i++) {
            List<String> row = rows.get(i);

            try {
                // Validate empty fields
                for (String field : row) {
                    if (field == null || field.trim().isEmpty()) {
                        throw new IllegalArgumentException("Empty field in row: " + row);
                    }
                }

                // Validate ID is integer
                Integer.parseInt(row.get(0));

                // Map row to header
                Map<String, String> rowMap = new LinkedHashMap<>();
                for (int j = 0; j < header.size(); j++) {
                    rowMap.put(header.get(j), row.get(j));
                }
                validData.add(rowMap);

            } catch (IllegalArgumentException e) {
                LOG.error("Validation error: {}", e.getMessage());
                invalidRows.append(String.join(",", row)).append("\n");
            }
        }

        // Set valid data as body for JSON conversion
        exchange.getIn().setBody(validData);

        // Save invalid rows separately
        if (invalidRows.length() > 0) {
            exchange.getContext().createProducerTemplate()
                    .sendBody("file:files/error?fileName=invalid-rows.csv", invalidRows.toString());
        }
    }
}

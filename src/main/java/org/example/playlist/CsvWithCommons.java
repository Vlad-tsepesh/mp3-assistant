package org.example.playlist;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVRecord;

import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;

public class CsvWithCommons {
    public List<String> extractSongs() throws Exception {
        List<String> hits = new ArrayList<>();
        try (CSVParser parser = new CSVParser(
                new FileReader("shazamlibrary.csv"),
                CSVFormat.DEFAULT.withDelimiter('\t'))) {

            for (CSVRecord record : parser) {
                String col1 = record.get(0);
                if (col1.indexOf('"') == -1) continue;
                col1 = String.join("+", col1.substring(col1.indexOf('"'), col1.lastIndexOf('"') + 1).split(","));

                hits.add(col1);
            }
        }
        return hits;
    }
}

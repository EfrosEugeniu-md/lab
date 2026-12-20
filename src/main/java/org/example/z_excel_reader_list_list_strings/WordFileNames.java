package org.example.z_excel_reader_list_list_strings;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class WordFileNames {

    public static String addTimestamp(String number, String fileName) {

        String name = fileName.replaceFirst("(?i)\\.xlsx?$", "");

        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy.MM.dd_HH.mm.ss"));

        return number + " " + name + " " + timestamp;
    }
}

package org.example.z_excel_reader_list_list_strings;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ExcelFileNames {

    public static List<String> getExcelFileNames(String folderPath) throws IOException {

        try (var files = Files.list(Path.of(folderPath))) {
            return files
                    .filter(Files::isRegularFile)
                    .filter(path -> {
                        String name = path.getFileName().toString().toLowerCase();
                        return name.endsWith(".xlsx") || name.endsWith(".xls");
                    })
                    .map(path -> path.getFileName().toString())
                    .sorted()
                    .toList();
        }
    }
}

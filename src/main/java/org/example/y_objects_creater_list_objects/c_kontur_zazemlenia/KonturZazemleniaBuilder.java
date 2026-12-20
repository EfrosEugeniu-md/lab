package org.example.y_objects_creater_list_objects.c_kontur_zazemlenia;

import java.util.ArrayList;
import java.util.List;

public class KonturZazemleniaBuilder {

    public static List<KonturZazemlenia> map(
            List<List<String>> rows) {

        List<KonturZazemlenia> result = new ArrayList<>();

        for (int i = 1; i < rows.size(); i++) {
            List<String> row = rows.get(i);
            if (row.isEmpty()) {
                continue;
            }
            KonturZazemlenia measurement =
                    new KonturZazemlenia(
                            getValue(row, 0),
                            getValue(row, 1),
                            getValue(row, 2),
                            getValue(row, 3),
                            getValue(row, 4),
                            getValue(row, 5),
                            getValue(row, 6),
                            getValue(row, 7),
                            getValue(row, 8),
                            getValue(row, 9),
                            getValue(row, 10),
                            getValue(row, 11)
                    );
            result.add(measurement);
        }
        return result;
    }

    private static String getValue(
            List<String> row, int index) {

        if (index >= row.size() || row.get(index) == null) {
            return "";
        }

        return row.get(index).trim();
    }
}


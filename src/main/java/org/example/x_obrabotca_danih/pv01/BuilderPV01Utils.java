package org.example.x_obrabotca_danih.pv01;

import java.util.*;

public class BuilderPV01Utils {

    public static List<List<Integer>> generateRandomData(int rowCount) {

        Random random = new Random();

        List<List<Integer>> result = new ArrayList<>();

        int[][] patterns = {
                {30, 40, 30, 40, 30, 30, 40, 30, 30, 40},
                {40, 20, 40, 20, 40, 40, 20, 40, 40, 20},
                {80, 70, 80, 70, 80, 80, 70, 80, 80, 70},
                {90, 80, 90, 80, 90, 90, 80, 90, 90, 80},
                {30, 20, 30, 20, 30, 30, 20, 30, 30, 20},
                {70, 60, 70, 60, 70, 70, 60, 70, 70, 60},
                {40, 50, 40, 50, 40, 40, 50, 40, 40, 50},
                {50, 40, 50, 40, 50, 50, 40, 50, 50, 40},
                {80, 90, 80, 90, 80, 80, 90, 80, 80, 90}
        };

        for (int i = 0; i < rowCount; i++) {

            int[] pattern = patterns[random.nextInt(patterns.length)];

            List<Integer> row = new ArrayList<>();

            for (int value : pattern) {
                row.add(value);
            }

            Collections.shuffle(row, random);

            result.add(row);
        }

        return result;
    }


    public static List<Integer> generateRandomRow(int value) {

        Random random = new Random();

        List<Integer> row = new ArrayList<>();

        // Возможные значения
        int[] values = {
                value - 10,
                value,
                value + 10
        };

        // Генерируем 10 значений
        for (int i = 0; i < 10; i++) {
            row.add(values[random.nextInt(values.length)]);
        }

        // Проверяем, чтобы было минимум два разных значения
        while (new HashSet<>(row).size() < 2) {
            row.set(random.nextInt(row.size()),
                    values[random.nextInt(values.length)]);
        }

        Collections.shuffle(row, random);

        return row;
    }
}

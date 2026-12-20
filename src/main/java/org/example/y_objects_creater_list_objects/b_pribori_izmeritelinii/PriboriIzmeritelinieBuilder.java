package org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii;


import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PriboriIzmeritelinieBuilder {

    public static List<PriboriIzmeritelinie> map(
            List<List<String>> rows) {

        List<PriboriIzmeritelinie> instruments = new ArrayList<>();

        for (List<String> row : rows) {

            // Пропускаем пустые строки
            if (row.isEmpty() || row.get(0).isBlank()) {
                continue;
            }

            PriboriIzmeritelinie instrument = new PriboriIzmeritelinie();

            instrument.setType(getValue(row, 0));
            instrument.setNumberOfUZina(getValue(row, 1));
            instrument.setDiapason(getValue(row, 2));
            instrument.setClassP(getValue(row, 3));
            instrument.setVerificationDate(parseDate(getValue(row, 4)));
            instrument.setValidUntil(parseDate(getValue(row, 5)));
            instrument.setCertificateNumber(getValue(row, 6));
            instrument.setMetrologyOrganization(getValue(row, 7));
            instrument.setFormCode(getValue(row, 8));

            instruments.add(instrument);
        }

        return instruments;
    }

    private static String getValue(List<String> row, int index) {
        return index < row.size() && row.get(index) != null
                ? row.get(index).trim()
                : "";
    }

    private static LocalDate parseDate(String value) {
        return value == null || value.isBlank()
                ? null
                : LocalDate.parse(value);
    }
}


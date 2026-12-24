package org.example.aaa;



import org.apache.poi.xwpf.usermodel.*;


public class Table01MetrologicalEquipment extends BaseTable {

    public Table01MetrologicalEquipment(XWPFDocument document) {
        super(document);
    }

    @Override
    public XWPFTable build() {

        XWPFTable table = createTable(4, 9);

        // Первая строка — основные заголовки
        setCell(table.getRow(0).getCell(0), "№ d/o", true, 9);
        setCell(table.getRow(0).getCell(1), "Tipul", true, 9);
        setCell(table.getRow(0).getCell(2), "Numărul de uzină", true, 9);
        setCell(table.getRow(0).getCell(3), "Caracteristici metrologice", true, 9);
        setCell(table.getRow(0).getCell(4), "", true, 9);
        setCell(table.getRow(0).getCell(5), "Verificarea metrologică, etalonare", true, 9);

        // Вторая строка — уточнение заголовков
        String[] headers = {
                "", "", "",
                "Diapazonul de măsurare",
                "Clasa de precizie",
                "Data verificării",
                "Termenul de valabilitate",
                "Nr. buletin de verificare",
                "Organismul de metrologie"
        };

        for (int i = 0; i < headers.length; i++) {
            setCell(table.getRow(1).getCell(i), headers[i], true, 9);
        }

        // Третья строка — нумерация столбцов
        for (int i = 0; i < 9; i++) {
            setCell(table.getRow(2).getCell(i),
                    String.valueOf(i + 1), true, 9);
        }

        // Четвёртая строка — данные
        for (int i = 0; i < 9; i++) {
            setCell(table.getRow(3).getCell(i), "", false, 9);
        }

        return table;
    }
}


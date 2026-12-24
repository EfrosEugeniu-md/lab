package org.example.w_obrabotka_word_doc.pv01_1_izolatiei_echipamentelor;


import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static org.example.w_obrabotka_word_doc.z_sostavnie_elementy.TablElrments.*;

public class pov1 {

    public static XWPFTable createMeasurementTable(
            XWPFDocument document, int dataRows) {

        int columns = 9;

        // 3 строки заголовка + строки данных
        XWPFTable table = document.createTable(3 + dataRows, columns);
        setColumnWidths(table);
        table.getRow(1).setHeight(500);

        // Шапка таблицы
        setText(table, 0, 0, "№ d/o");
        setText(table, 0, 1, "Tipul");
        setText(table, 0, 2, "Numărul de uzină");
        setText(table, 0, 3, "Caracteristici metrologice");
        setText(table, 0, 5, "Verificarea metrologică, etalonare");

        // Подзаголовки
        setText(table, 1, 3, "Diapazonul de măsurare");
        setText(table, 1, 4, "Clasa de precizie");
        setText(table, 1, 5, "Data verificării");
        setText(table, 1, 6, "Termenul de valabilitate");
        setText(table, 1, 7, "Nr. buletin de verificare");
        setText(table, 1, 8, "Organismul de metrologie");

        // Нумерация столбцов
        for (int i = 0; i < columns; i++) {
            setText(table, 2, i, String.valueOf(i + 1));
        }

        // Сначала вертикальное объединение
        mergeVertical(table, 0, 0, 1);
        mergeVertical(table, 1, 0, 1);
        mergeVertical(table, 2, 0, 1);

// Затем горизонтальное
        mergeHorizontal(table, 0, 3, 4);
        mergeHorizontal(table, 0, 4, 7);



//
        // Форматирование заголовка
        for (int r = 0; r < 3; r++) {
            XWPFTableRow row = table.getRow(r);

            for (XWPFTableCell cell : row.getTableCells()) {
                formatCell(cell, true);
            }
        }
//
        // Форматирование строк данных
        for (int r = 3; r < 3 + dataRows; r++) {
            for (XWPFTableCell cell : table.getRow(r).getTableCells()) {
                formatCell(cell, false);
            }
        }

        setText(table, 2, 0, "1");
        setText(table, 2, 1, "М - 372");
        setText(table, 2, 2, "9115518");
        setText(table, 2, 3, "0,1- ∞ (Ом)");
        setText(table, 2, 4, "1,5");
        setText(table, 2, 5, "24.07.2026");
        setText(table, 2, 6, "24.07.2027");
        setText(table, 2, 7, "MD 10 3.3 - 698/1026");
        setText(table, 2, 8, "Institutul National de Metrologie");


        return table;
    }


    private static void mergeVertical(
            XWPFTable table, int col,
            int fromRow, int toRow) {

        for (int r = fromRow; r <= toRow; r++) {

            XWPFTableCell cell = table.getRow(r).getCell(col);

            CTTcPr tcPr = cell.getCTTc().isSetTcPr()
                    ? cell.getCTTc().getTcPr()
                    : cell.getCTTc().addNewTcPr();

            CTVMerge vMerge = tcPr.addNewVMerge();

            vMerge.setVal(r == fromRow
                    ? STMerge.RESTART
                    : STMerge.CONTINUE);
        }
    }


    private static void setColumnWidths(XWPFTable table) {

        // Ширина столбцов в twips
        int[] widths = {
                300, 1600, 1000, 900, 900, 900, 900, 1200, 2000
        };

        for (XWPFTableRow row : table.getRows()) {
            for (int i = 0; i < widths.length; i++) {
                CTTcPr tcPr = row.getCell(i).getCTTc()
                        .isSetTcPr()
                        ? row.getCell(i).getCTTc().getTcPr()
                        : row.getCell(i).getCTTc().addNewTcPr();

                CTTblWidth tcW = tcPr.isSetTcW()
                        ? tcPr.getTcW()
                        : tcPr.addNewTcW();

                tcW.setW(BigInteger.valueOf(widths[i]));
                tcW.setType(STTblWidth.DXA);
            }
        }
    }


}


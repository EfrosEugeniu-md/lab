package org.example.pv_obrabotka_word_doc.pv03_2_conform_NAIE_6;


import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.TablElrments.*;

public class Pv03_2_Postroiteli_Table {

    public static XWPFTable createMeasurementTable(
            XWPFDocument document, int dataRows) {

        int columns = 12;

        // 3 строки заголовка + строки данных
        XWPFTable table = document.createTable(3 + dataRows, columns);
        setColumnWidths(table);
        table.getRow(1).setHeight(1134);
        // Шапка таблицы
        setText(table, 0, 0, "№ d/o");
        setText(table, 0, 1,
                "Circuitul verificat, locul amplasării aparatului de protecție");

        setText(table, 0, 2, "Aparatul de protecție");
        setText(table, 0, 6,
                "Rezistența măsurată a buclei fază-nul, Zbuc,(Ω)\n" +
                        "sau curentul de scurtcircuit Isc, (А)\n");
        setText(table, 0, 9, "Curentul de scurtcircuit monofazat minim calculat sau măsurat (А)");
        setText(table, 0, 10, "Multiplicitatea curentului de s.c. față de curentul de declanșare\n" +
                "(Isc/Idecl)\n");

        // Подзаголовки
        setText(table, 1, 2, "Tip");
        setText(table, 1, 3, "Tip declanșator*");
        setText(table, 1, 4, "Inominal \n" +
                "disjunctor/fuzibil\n");
        setText(table, 1, 5, "Curentul de declanșare** Idecl");

        setText(table, 1, 6, "Zf-o L1");
        setText(table, 1, 7, "Zf-o L2");
        setText(table, 1, 8, "Zf-o L3");

        setText(table, 1, 10, "K****normativ\n" +
                "≥\n");
        setText(table, 1, 11, "Kcalculat");

        // Нумерация столбцов
        for (int i = 0; i < columns; i++) {
            setText(table, 2, i, String.valueOf(i + 1));
        }


        // Сначала вертикальное объединение
        mergeVertical(table, 0, 0, 1);
        mergeVertical(table, 1, 0, 1);
        mergeVertical(table, 9, 0, 1);
//
//// Затем горизонтальное
        mergeHorizontal(table, 0, 2, 5);
        mergeHorizontal(table, 0, 3, 5);
        mergeHorizontal(table, 0, 5, 6);

        int[] verticalColumnsFirstRows = {0,4};

        for (int col : verticalColumnsFirstRows) {
            setVerticalText(table.getRow(0).getCell(col));
        }

        int[] verticalColumnsSecondRows = {3,4,5,6,7,8,11};

        for (int col : verticalColumnsSecondRows) {
            setVerticalText(table.getRow(1).getCell(col));
        }

        // Форматирование заголовка
        for (int r = 0; r < 3; r++) {
            XWPFTableRow row = table.getRow(r);

            for (XWPFTableCell cell : row.getTableCells()) {
                formatCell(cell, true);
            }
        }

        // Форматирование строк данных
        for (int r = 3; r < 3 + dataRows; r++) {
            for (XWPFTableCell cell : table.getRow(r).getTableCells()) {
                formatCell(cell, false);
            }
        }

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
                600,  // 1. № d/o
                4050, // 2. Circuitul verificat
                1700, // 3. Tip
                700,  // 4. Tip declanșator
                700,  // 5. Inominal
                700,  // 6. Curba
                700,  // 7. Zf-o L1
                700,  // 8. Zf-o L2
                700,  // 9. Zf-o L3
                700,  // 10. Isc
                850,  // 11. Normativ
                1150  // 12. Conform curbei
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


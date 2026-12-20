package org.example.w_obrabotka_word_doc.g_petlea_faza_null;


import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class PostroiteliTableFazaNull {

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
                "Rezistența măsurată a buclei fază-nul, Rb,(Ω)");
        setText(table, 0, 9, "Isc***");
        setText(table, 0, 10, "Timpul de acționare a protecției, (s)");

        // Подзаголовки
        setText(table, 1, 2, "Tip");
        setText(table, 1, 3, "Tip declanșator*");
        setText(table, 1, 4, "Inominal");
        setText(table, 1, 5, "Curba de declanșare**");

        setText(table, 1, 6, "Zf-o L1");
        setText(table, 1, 7, "Zf-o L2");
        setText(table, 1, 8, "Zf-o L3");

        setText(table, 1, 10, "Normativ");
        setText(table, 1, 11, "Conform curbei de declanșare");

        // Нумерация столбцов
        for (int i = 0; i < columns; i++) {
            setText(table, 2, i, String.valueOf(i + 1));
        }

//        // Горизонтальное объединение
//        mergeHorizontal(table, 0, 2, 5);
//        mergeHorizontal(table, 0, 3, 5);
//        mergeHorizontal(table, 0, 5, 6);
////
//        // Вертикальное объединение
//        mergeVertical(table, 0, 0, 2);
//        mergeVertical(table, 1, 0, 2);
//        mergeVertical(table, 9, 0, 2);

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

    private static void setText(
            XWPFTable table, int row, int col, String text) {

        XWPFTableCell cell = table.getRow(row).getCell(col);
        cell.removeParagraph(0);

        XWPFParagraph paragraph = cell.addParagraph();
        paragraph.setAlignment(ParagraphAlignment.CENTER);

        XWPFRun run = paragraph.createRun();
        run.setFontFamily("Times New Roman");
        run.setFontSize(9);
        run.setText(text);
    }

    private static void mergeHorizontal(
            XWPFTable table, int rowIndex,
            int fromCol, int toCol) {

        XWPFTableRow row = table.getRow(rowIndex);

        XWPFTableCell firstCell = row.getCell(fromCol);

        CTTcPr tcPr = firstCell.getCTTc().isSetTcPr()
                ? firstCell.getCTTc().getTcPr()
                : firstCell.getCTTc().addNewTcPr();

        CTDecimalNumber gridSpan = tcPr.isSetGridSpan()
                ? tcPr.getGridSpan()
                : tcPr.addNewGridSpan();

        gridSpan.setVal(BigInteger.valueOf(toCol - fromCol + 1));

        for (int col = toCol; col > fromCol; col--) {
            row.removeCell(col);
        }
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

    private static void formatCell(
            XWPFTableCell cell, boolean header) {

        cell.setVerticalAlignment(
                XWPFTableCell.XWPFVertAlign.CENTER);

        for (XWPFParagraph paragraph : cell.getParagraphs()) {
            paragraph.setAlignment(ParagraphAlignment.CENTER);
            paragraph.setSpacingBefore(0);
            paragraph.setSpacingAfter(0);

            for (XWPFRun run : paragraph.getRuns()) {
                run.setFontFamily("Times New Roman");
                run.setFontSize(9);
                run.setBold(header);
            }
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

    private static void setVerticalText(
            XWPFTableCell cell) {

        CTTcPr tcPr = cell.getCTTc().isSetTcPr()
                ? cell.getCTTc().getTcPr()
                : cell.getCTTc().addNewTcPr();

        tcPr.addNewTextDirection()
                .setVal(STTextDirection.BT_LR);

        cell.setVerticalAlignment(
                XWPFTableCell.XWPFVertAlign.CENTER);
    }

}


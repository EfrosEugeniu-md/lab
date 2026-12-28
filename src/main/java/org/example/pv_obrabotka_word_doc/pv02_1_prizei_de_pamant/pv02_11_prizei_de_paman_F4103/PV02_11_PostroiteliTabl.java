package org.example.pv_obrabotka_word_doc.pv02_1_prizei_de_pamant.pv02_11_prizei_de_paman_F4103;


import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.TablElrments.*;

public class PV02_11_PostroiteliTabl {

    public static XWPFTable createTable(
            XWPFDocument document, int dataRows) {

        int columns = 15;

        // 3 строки заголовка + строки данных
        XWPFTable table = document.createTable(3 + dataRows, columns);
        setColumnWidths(table);//задание ширины таблицы
        table.getRow(1).setHeight(1700);//задание высоты 1 строки

        // Шапка таблицы
        setText(table, 0, 0, "№ d/o");
        setText(table, 0, 1, "Destinația prizei de pământ");
        setText(table, 0, 2, "Locul măsurării");
        setText(table, 0, 3, "Distanța până la electrodul de curent  L (m)");
        setText(table, 0, 4, "Măsurări la poziționarea electrodului de potențial");
        setText(table, 0, 11, "Rezistența prizei de pământ (Ω)");
        setText(table, 0, 14, "Кcorecție");

        // Подзаголовки
        setText(table, 1, 4, "0,2 L");
        setText(table, 1, 5, "0,3 L");
        setText(table, 1, 6, "0,4 L");
        setText(table, 1, 7, "0,5 L");
        setText(table, 1, 8, "0,6 L");
        setText(table, 1, 9, "0,7 L");
        setText(table, 1, 10, "0,8 L");

        setText(table, 1, 11, "Măsurată");
        setText(table, 1, 12, "Ajustată");
        setText(table, 1, 13, "Normativ\n" +                "≤\n");


        // Нумерация столбцов
        for (int i = 0; i < columns; i++) {
            setText(table, 2, i, String.valueOf(i + 1));
        }


        // Сначала вертикальное объединение
        mergeVertical(table, 0, 0, 1);
        mergeVertical(table, 1, 0, 1);
        mergeVertical(table, 2, 0, 1);
        mergeVertical(table, 3, 0, 1);
        mergeVertical(table, 14, 0, 1);




//
//// Затем горизонтальное
        mergeHorizontal(table, 0, 4, 10);
        mergeHorizontal(table, 0, 5, 7);


        int[] verticalColumnsFirstRows = {3,6};

        for (int col : verticalColumnsFirstRows) {
            setVerticalText(table.getRow(0).getCell(col));
        }
//
//        int[] verticalColumnsSecondRows = { 5, 6, 7, 8,9};
//
//        for (int col : verticalColumnsSecondRows) {
//            setVerticalText(table.getRow(1).getCell(col));
//        }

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

        for (int i=3;i<10;i++){
            setText(table, i, 0, "999");
            setText(table, i, 1, "РЩ - Технологичное оборудование №1");
            setText(table, i, 2, "0.22/.4");
            setText(table, i, 3, "ППВ 3х2,5");
            setText(table, i, 4, "1000");
            setText(table, i, 5, "999");
            setText(table, i, 6, "999");
            setText(table, i, 7, "999");


            setText(table, i+12
                    , 0, "999");
            setText(table, i+12
                    , 1, "РЩ - оборудование №1");
            setText(table, i+12
                    , 2, "0.22");
            setText(table, i+12
                    , 3, "avvg 3х2,5");
            setText(table, i+12
                    , 4, "1000");
            setText(table, i+12
                    , 5, "999");
            setText(table, i+12
                    , 6, "999");
            setText(table, i+12
                    , 7, "999");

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
                3000, // 2. Circuitul verificat
                1500, // 3. Tip
                1500,  // 4. Tip declanșator
                1000,  // 5. Inominal
                900,  // 6. Curba
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900,  // 7. Zf-o L1
                900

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


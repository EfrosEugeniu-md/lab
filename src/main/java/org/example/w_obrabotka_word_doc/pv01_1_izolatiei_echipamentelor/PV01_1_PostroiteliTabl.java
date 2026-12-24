package org.example.w_obrabotka_word_doc.pv01_1_izolatiei_echipamentelor;


import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static org.example.w_obrabotka_word_doc.z_common_elements.TablElrments.*;

public class PV01_1_PostroiteliTabl {

    public static XWPFTable createPV01_1_Table(
            XWPFDocument document, int dataRows) {

        int columns = 16;

        // 3 строки заголовка + строки данных
        XWPFTable table = document.createTable(3 + dataRows, columns);
        setColumnWidths(table);//задание ширины таблицы
        table.getRow(1).setHeight(1134);//задание высоты 1 строки

        // Шапка таблицы
        setText(table, 0, 0, "№ d/o");
        setText(table, 0, 1, "Denumirea circuitului măsurat");
        setText(table, 0, 2, "Tensi-" + "unea de lucru," + "Un, V");
        setText(table, 0, 3, "Tipul cablului, numărul de conductoare, secțiunea mm2");
        setText(table, 0, 4, "UMΩ,\n" + "V\n");
        setText(table, 0, 5, "Rezistența de izolație măsurată MΩ");
        setText(table, 0, 15, "Rizo,\n" + "normativă\n" + "MΩ\n" + "≥\n");

        // Подзаголовки
        setText(table, 1, 5, "L1-L2");
        setText(table, 1, 6, "L2-L3");
        setText(table, 1, 7, "L3-L1");
        setText(table, 1, 8, "L1-N(PEN)");
        setText(table, 1, 9, "L2-N(PEN)");
        setText(table, 1, 10, "L3-N(PEN)");
        setText(table, 1, 11, "L1-PE");
        setText(table, 1, 12, "L2-PE");
        setText(table, 1, 13, "L3-PE");
        setText(table, 1, 14, "N-PE");

        // Нумерация столбцов
        for (int i = 0; i < columns; i++) {
            setText(table, 2, i, String.valueOf(i + 1));
        }


        // Сначала вертикальное объединение
        mergeVertical(table, 0, 0, 1);
        mergeVertical(table, 1, 0, 1);
        mergeVertical(table, 2, 0, 1);
        mergeVertical(table, 3, 0, 1);
        mergeVertical(table, 4, 0, 1);
        mergeVertical(table, 15, 0, 1);
//
//// Затем горизонтальное
        mergeHorizontal(table, 0, 5, 14);


        int[] verticalColumnsFirstRows = {0, 4};

        for (int col : verticalColumnsFirstRows) {
            setVerticalText(table.getRow(0).getCell(col));
        }

        int[] verticalColumnsSecondRows = { 5, 6, 7, 8,9,10, 11,12,13,14};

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

        for (int i=2;i<10;i++){
            setText(table, i, 0, "999");
            setText(table, i, 1, "РЩ - Технологичное оборудование №1");
            setText(table, i, 2, "0.22/.4");
            setText(table, i, 3, "ППВ 3х2,5");
            setText(table, i, 4, "1000");
            setText(table, i, 5, "999");
            setText(table, i, 6, "999");
            setText(table, i, 7, "999");
            setText(table, i, 8, "999");
            setText(table, i, 9, "999");
            setText(table, i, 10, "999");
            setText(table, i, 11, "999");
            setText(table, i, 12, "999");
            setText(table, i, 13, "999");
            setText(table, i, 14, "999");
            setText(table, i, 15, "0,5");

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
            setText(table, i+12
                    , 8, "999");
            setText(table, i+12
                    , 9, "999");
            setText(table, i+12
                    , 10, "999");
            setText(table, i+12
                    , 11, "999");
            setText(table, i+12
                    , 12, "999");
            setText(table, i+12
                    , 13, "999");
            setText(table, i+12
                    , 14, "999");
            setText(table, i+12
                    , 15, "0,5");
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
                700,  // 11. Normativ
                700,  // 12. Conform curbei
                700,  // 12. Conform curbei
                700,  // 12. Conform curbei
                700,  // 12. Conform curbei
                700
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


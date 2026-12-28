package org.example.pv_obrabotka_word_doc.pv09_9_common_elements;


import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.TablElrments.*;

public class PodpisiTable {

    public static XWPFTable createTable(
            XWPFDocument document, int dataRows) {

        int columns = 2;

        // 3 строки заголовка + строки данных
        XWPFTable table = document.createTable(5 , columns);
        setColumnWidths(table);
        table.getRow(1).setHeight(500);

        // Шапка таблицы
        setText(table, 0, 0, "Măsurătorile efectuate:");
        setText(table, 0, 1, " ");

        setText(table, 1, 0, "Șef de laborator");
        setText(table, 1, 1, "E. Efros        _____________________ ");

        setText(table, 2, 0, "Membru de echipa  ");
        setText(table, 2, 1, "P. Pedcenco   _____________________ ");

        setText(table, 3, 0, "Process verbal a primit:");
        setText(table, 3, 1, "____________________ (                                       .) ");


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
        for (int r = 3; r < 3 ; r++) {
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
                3000, 3000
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


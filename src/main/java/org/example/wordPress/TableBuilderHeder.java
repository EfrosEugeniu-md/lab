package org.example.wordPress;


import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class  TableBuilderHeder{

    public static void createHeader(XWPFDocument doc) {

        // Таблица 2 x 2
        XWPFTable table = doc.createTable(2, 2);

        table.setWidth("100%");

        // Первая строка — две колонки
        setCellWidth(table.getRow(0).getCell(0), 4800);
        setCellWidth(table.getRow(0).getCell(1), 5200);

        // Левая часть
        XWPFTableCell left = table.getRow(0).getCell(0);
        left.removeParagraph(0);

        addText(left, "LABORATORUL ELECTROTEHNIC",
                14, true, true, ParagraphAlignment.LEFT);

        addText(left, "Nr. 112 din 22.04.2026",
                14, true, true, ParagraphAlignment.CENTER);

        addText(left, "Valabil până la «21» aprilie 2031.",
                14, false, false, ParagraphAlignment.LEFT);

        // Правая часть
        XWPFTableCell right = table.getRow(0).getCell(1);
        right.removeParagraph(0);

        addText(right, "Aprobat :",
                12, false, false, ParagraphAlignment.LEFT);

        addText(right, "Șef laborator _____________________",
                12, false, false, ParagraphAlignment.LEFT);

        addText(right, "/ Efros E./",
                12, false, false, ParagraphAlignment.CENTER);

        addText(right, "„01” decembrie 2026.",
                12, false, false, ParagraphAlignment.CENTER);

        addText(right, "Beneficiarul : Efes Vitanta Moldova Brewery",
                12, false, false, ParagraphAlignment.LEFT);

        addText(right, "Obiectul: „Secția malț”",
                12, false, false, ParagraphAlignment.LEFT);

        addText(right, "Adresa: Strada Uzinelor 167, Chișinău",
                12, false, false, ParagraphAlignment.LEFT);

        // Вторая строка — одна ячейка на всю ширину
        XWPFTableRow secondRow = table.getRow(1);

        XWPFTableCell bottom = secondRow.getCell(0);

        CTTcPr tcPr = bottom.getCTTc().addNewTcPr();
        tcPr.addNewGridSpan().setVal(BigInteger.valueOf(2));

        secondRow.removeCell(1);

        bottom.removeParagraph(0);

        addText(bottom,
                "Data efectuării măsurărilor: «17» noiembrie, 2026.",
                12, false, false, ParagraphAlignment.LEFT);

        addText(bottom,
                "Nr. autorizației (dispoziției) de lucru bbb, Admitentul ccc",
                12, false, false, ParagraphAlignment.LEFT);

        // Убираем границы таблицы
        setNoBorders(table);
    }

    private static void addText(
            XWPFTableCell cell,
            String text,
            int fontSize,
            boolean bold,
            boolean italic,
            ParagraphAlignment alignment) {

        XWPFParagraph paragraph = cell.addParagraph();

        paragraph.setAlignment(alignment);
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);
        paragraph.setSpacingBetween(1.0);

        XWPFRun run = paragraph.createRun();

        run.setFontFamily("Times New Roman");
        run.setFontSize(fontSize);
        run.setBold(bold);
        run.setItalic(italic);
        run.setText(text);
    }

    private static void setCellWidth(
            XWPFTableCell cell, int width) {

        CTTcPr tcPr = cell.getCTTc().getTcPr();

        if (tcPr == null) {
            tcPr = cell.getCTTc().addNewTcPr();
        }

        CTTblWidth tcW = tcPr.addNewTcW();
        tcW.setW(BigInteger.valueOf(width));
        tcW.setType(STTblWidth.DXA);
    }

    private static void setNoBorders(XWPFTable table) {

        CTTblPr tblPr = table.getCTTbl().getTblPr();

        CTTblBorders borders = tblPr.addNewTblBorders();

        borders.addNewTop().setVal(STBorder.NIL);
        borders.addNewBottom().setVal(STBorder.NIL);
        borders.addNewLeft().setVal(STBorder.NIL);
        borders.addNewRight().setVal(STBorder.NIL);
        borders.addNewInsideH().setVal(STBorder.NIL);
        borders.addNewInsideV().setVal(STBorder.NIL);
    }

}


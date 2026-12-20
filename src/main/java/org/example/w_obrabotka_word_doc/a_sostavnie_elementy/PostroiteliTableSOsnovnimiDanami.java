package org.example.w_obrabotka_word_doc.a_sostavnie_elementy;


import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class PostroiteliTableSOsnovnimiDanami {

    public static void createHeader(XWPFDocument doc, OsnovnieDanie technicalReport) {

        // Таблица 2 x 2
        XWPFTable table = doc.createTable(2, 2);

        table.setWidth("100%");

        // Первая строка — две колонки
        setCellWidth(table.getRow(0).getCell(0), 4800);
        setCellWidth(table.getRow(0).getCell(1), 5200);

        // Левая часть
        XWPFTableCell left = table.getRow(0).getCell(0);
        left.removeParagraph(0);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_iaceice(left, ParagraphAlignment.CENTER, 0, 0);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryName(), true, true, true, 12);

        xwpfParagraph = sozdanie_stroki_v_iaceice(left, ParagraphAlignment.CENTER, 0, 0);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "LABORATORUL ELECTROTEHNIC", true, true, true, 12);

        xwpfParagraph = sozdanie_stroki_v_iaceice(left, ParagraphAlignment.CENTER, 0, 0);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Nr. 112 din 22.04.2026", true, true, true, 12);

        xwpfParagraph = sozdanie_stroki_v_iaceice(left, ParagraphAlignment.LEFT, 0, 0);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "valabilă până la    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratory_Valid_Do(), true, false, true, 12);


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


    private static XWPFParagraph sozdanie_stroki_v_iaceice(XWPFTableCell cell, ParagraphAlignment paragraphAlignment, int probel_vperedi, int probel_szadi) {
        XWPFParagraph paragraph = cell.addParagraph();

        paragraph.setAlignment(paragraphAlignment);
        paragraph.setSpacingBefore(probel_vperedi);
        paragraph.setSpacingAfter(probel_szadi);
        paragraph.setSpacingBetween(1.0);
        paragraph.setSpacingLineRule(LineSpacingRule.AUTO);
        return paragraph;
    }

    private static XWPFRun sozdati_ciasti_stroki_v_stroke(XWPFParagraph stroka, String text_podstroki, boolean bold_jirnii, boolean italic_naklonii, boolean underline_podcerkivanie, int fontSize_razmer) {
        XWPFRun pod_stroka = stroka.createRun();

        pod_stroka.setFontFamily("Times New Roman");
        pod_stroka.setFontSize(fontSize_razmer);
        pod_stroka.setBold(bold_jirnii);
        pod_stroka.setItalic(italic_naklonii);
        pod_stroka.setUnderline(underline_podcerkivanie
                ? UnderlinePatterns.SINGLE
                : UnderlinePatterns.NONE);
        pod_stroka.setText(text_podstroki == null ? "" : text_podstroki);
        return pod_stroka;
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


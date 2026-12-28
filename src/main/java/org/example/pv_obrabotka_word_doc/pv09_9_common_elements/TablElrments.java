package org.example.pv_obrabotka_word_doc.pv09_9_common_elements;

import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class TablElrments {

    public static void setText(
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

public static void mergeHorizontal(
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

    public static void formatCell(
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


    public static void setVerticalText(
            XWPFTableCell cell) {

        CTTcPr tcPr = cell.getCTTc().isSetTcPr()
                ? cell.getCTTc().getTcPr()
                : cell.getCTTc().addNewTcPr();

        tcPr.addNewTextDirection()
                .setVal(STTextDirection.BT_LR);

        cell.setVerticalAlignment(
                XWPFTableCell.XWPFVertAlign.CENTER);
    }

    public static void addText(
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


    public static XWPFParagraph sozdanie_stroki_v_iaceice(XWPFTableCell cell, ParagraphAlignment paragraphAlignment, int probel_vperedi, int probel_szadi) {
        XWPFParagraph paragraph = cell.addParagraph();

        paragraph.setAlignment(paragraphAlignment);
        paragraph.setSpacingBefore(probel_vperedi);
        paragraph.setSpacingAfter(probel_szadi);
        paragraph.setSpacingBetween(1.0);
        paragraph.setSpacingLineRule(LineSpacingRule.AUTO);
        return paragraph;
    }

    public static XWPFRun sozdati_ciasti_stroki_v_stroke(XWPFParagraph stroka, String text_podstroki, boolean bold_jirnii, boolean italic_naklonii, boolean underline_podcerkivanie, int fontSize_razmer) {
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


    public static void setCellWidth(
            XWPFTableCell cell, int width) {

        CTTcPr tcPr = cell.getCTTc().getTcPr();

        if (tcPr == null) {
            tcPr = cell.getCTTc().addNewTcPr();
        }

        CTTblWidth tcW = tcPr.addNewTcW();
        tcW.setW(BigInteger.valueOf(width));
        tcW.setType(STTblWidth.DXA);
    }

    public static void setNoBorders(XWPFTable table) {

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

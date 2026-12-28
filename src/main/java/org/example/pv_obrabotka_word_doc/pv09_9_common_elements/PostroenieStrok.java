package org.example.pv_obrabotka_word_doc.pv09_9_common_elements;

import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

public class PostroenieStrok {
    public static void sozdanie_stroki_s_tekstom(XWPFDocument doc, String text, ParagraphAlignment paragraphAlignment, boolean bold, boolean italic, boolean underline, int fontSize) {
        XWPFParagraph paragraph = doc.createParagraph();

        paragraph.setAlignment(paragraphAlignment);
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);
        paragraph.setSpacingBetween(1.0);
        paragraph.setSpacingLineRule(LineSpacingRule.AUTO);

        XWPFRun run = paragraph.createRun();

        run.setFontFamily("Times New Roman");
        run.setFontSize(fontSize);
        run.setBold(bold);
        run.setItalic(italic);
        run.setUnderline(underline
                ? UnderlinePatterns.SINGLE
                : UnderlinePatterns.NONE);
        run.setText(text == null ? "" : text);
    }

    public static XWPFParagraph sozdanie_stroki_v_document(XWPFDocument doc, ParagraphAlignment paragraphAlignment) {
        return sozdanie_stroki_v_document(doc,
                paragraphAlignment, 0, 0
        );
    }

    public static XWPFParagraph sozdanie_stroki_v_document(XWPFDocument doc, ParagraphAlignment paragraphAlignment, int probel_vperedi, int probel_szadi) {
        XWPFParagraph paragraph = doc.createParagraph();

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

    public static void extractedPricina(XWPFDocument doc, OsnovnieDanie technicalReport) {
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Necesitatea măsurării", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "profilactice", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "profilactice", ParagraphAlignment.CENTER,
                false, false, false, 10);
    }

    public static void extractedPogoda(XWPFDocument doc, OsnovnieDanie technicalReport) {
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Condițiile climaterice la efectuarea măsurărilor", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Temperatura aerului _______ °С.   Umiditatea relativă a aerului _______ %.   ", ParagraphAlignment.CENTER,
                false, false, false, 10);
    }

}

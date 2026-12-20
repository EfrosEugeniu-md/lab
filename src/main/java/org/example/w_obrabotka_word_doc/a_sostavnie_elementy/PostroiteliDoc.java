package org.example.w_obrabotka_word_doc.a_sostavnie_elementy;

import org.apache.poi.xwpf.usermodel.BreakType;
import org.apache.poi.xwpf.usermodel.XWPFDocument;

public class PostroiteliDoc {

    public static void nastroikaWordDokumenta(XWPFDocument doc) {
        // Page settings
        var settings = doc.getDocument().getBody().addNewSectPr();
        var pageSize = settings.addNewPgSz();

        pageSize.setW(11906);
        pageSize.setH(16838);

        var margins = settings.addNewPgMar();
        margins.setTop(650);
        margins.setBottom(650);
        margins.setLeft(850);
        margins.setRight(850);

        // Default font
        doc.createStyles();
    }

    public static void dobavitiRazrivStraniti(XWPFDocument doc) {
        doc.createParagraph().createRun().addBreak(BreakType.PAGE);
    }
}

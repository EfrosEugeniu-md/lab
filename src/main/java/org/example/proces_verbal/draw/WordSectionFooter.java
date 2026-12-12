package org.example.proces_verbal.draw;



import org.apache.poi.xwpf.model.XWPFHeaderFooterPolicy;
import org.apache.poi.xwpf.usermodel.*;
import org.apache.poi.wp.usermodel.HeaderFooterType;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public class WordSectionFooter {

    /**
     * Добавляет нижний колонтитул к текущему разделу.
     *
     * ВНИМАНИЕ:
     * Раздел должен быть предварительно создан.
     */
    public static void addFooter(
            XWPFDocument doc,
            String leftText
    ) {

        XWPFHeaderFooterPolicy policy =
                doc.getHeaderFooterPolicy();

        if (policy == null) {
            policy = doc.createHeaderFooterPolicy();
        }

        XWPFFooter footer = policy.createFooter(
                STHdrFtr.DEFAULT
        );

        XWPFParagraph paragraph = footer.createParagraph();

        paragraph.setAlignment(ParagraphAlignment.CENTER);

        // Табуляция для размещения текста по краям
        CTPPr pPr = paragraph.getCTP().getPPr();

        if (pPr == null) {
            pPr = paragraph.getCTP().addNewPPr();
        }

        CTTabs tabs = pPr.addNewTabs();
        CTTabStop tab = tabs.addNewTab();

        tab.setVal(STTabJc.RIGHT);
        tab.setPos(BigInteger.valueOf(9000));

        // Текст слева
        XWPFRun left = paragraph.createRun();
        left.setFontFamily("Times New Roman");
        left.setFontSize(9);
        left.setText(leftText);

        // Переход к правой части
        XWPFRun right = paragraph.createRun();
        right.addTab();
        right.setFontFamily("Times New Roman");
        right.setFontSize(9);

        right.setText("Pagina ");

        // Поле PAGE
        CTFldChar begin = right.getCTR().addNewFldChar();
        begin.setFldCharType(STFldCharType.BEGIN);

        XWPFRun instruction = paragraph.createRun();
        instruction.getCTR().addNewInstrText().setStringValue(" PAGE ");

        XWPFRun endRun = paragraph.createRun();

        CTFldChar end = endRun.getCTR().addNewFldChar();
        end.setFldCharType(STFldCharType.END);
    }
}


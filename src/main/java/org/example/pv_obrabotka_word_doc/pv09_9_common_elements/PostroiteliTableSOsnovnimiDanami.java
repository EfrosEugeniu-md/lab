package org.example.pv_obrabotka_word_doc.pv09_9_common_elements;


import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.TablElrments.*;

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


}


package org.example.pv_obrabotka_word_doc.pv02_1_prizei_de_pamant;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PodpisiTable;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroiteliTableSOsnovnimiDanami;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PriborsTable;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.sozdanie_stroki_v_document;
import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;


public class PV02_1__prizei_de_pamant {
    public static void zapolnenie_protokola(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc, technicalReport);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 16);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 16);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "PROCES-VERBAL № 01/1", ParagraphAlignment.CENTER,
                true, false, false, 12);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Măsurarea rezistenței prizei de pământ", ParagraphAlignment.CENTER,
                true, false, false, 11);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "((cu aparatul tip M416) ", ParagraphAlignment.CENTER,
                false, false, false, 10);


        ///videleti v metod
        PostroenieStrok.extractedPogoda(doc,technicalReport);
        PostroenieStrok.extractedPricina(doc,technicalReport);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);

        XWPFParagraph xwpfParagraph
                = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "1. Tipul solului:", false, false, false, 10);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " Humus agrilos  ", true, false, true, 10);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, ",  2. Caracteristica solului: ", false, false, false, 10);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " : puțin umed.   ", true, false, true, 10);

        xwpfParagraph
                = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "3. Priza de pămînt este destinată pentru instalații electrice cu tensiunea: ", false, false, false, 10);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " sub 1000 V.,   ", true, false, true, 10);

        xwpfParagraph
                = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "4. Rezistivitatea solului:  ", false, false, false, 10);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " <100-Ω *m.,   ", true, false, true, 10);


        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 7);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "5. Măsurările au fost efectuate cu mijloacele de măsurare:", ParagraphAlignment.LEFT,
                true, false, false, 10);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);

        PriborsTable.createPriborTable(doc, 1);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "6. Rezultatele măsurărilor:", ParagraphAlignment.LEFT,
                true, false, false, 10);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);
        PV02_1_PostroiteliTabl.createTable(doc,1);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 12);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "CONCLUZIE Rezistența măsurată a prizei de pământ este in limita prevăzută de norme NE1-01: 2019 (Vezi tabelele X și 38).", ParagraphAlignment.LEFT,
                true, false, false, 10);

        PodpisiTable.createTable(doc,3);

    }


}

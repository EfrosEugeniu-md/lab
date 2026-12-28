package org.example.pv_obrabotka_word_doc.pv02_1_prizei_de_pamant.pv02_11_prizei_de_paman_F4103;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroiteliTableSOsnovnimiDanami;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PriborsTable;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.sozdanie_stroki_v_document;
import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;


public class PV02_1__prizei_de_paman_F4103 {
    public static void zapolnenie_protokola(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc, technicalReport);


        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 16);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "PROCES-VERBAL № _____", ParagraphAlignment.CENTER,
                true, false, false, 12);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Măsurări ale rezistenței electrice a izolației echipamentelor, aparatelor și liniilor electrice", ParagraphAlignment.CENTER,
                true, false, false, 11);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "(aparate electrice, circuitele secundare, cablurile cu secțiunea până la 16 mm2, rețelele de iluminat ", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "cu tensiunea până la 1000 V etc)", ParagraphAlignment.CENTER,
                false, false, false, 10);

        ///videleti v metod
        PostroenieStrok.extractedPogoda(doc,technicalReport);
        PostroenieStrok.extractedPricina(doc,technicalReport);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);

        PriborsTable.createPriborTable(doc, 1);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);
        PV02_11_PostroiteliTabl.createTable(doc,30);
    }


}

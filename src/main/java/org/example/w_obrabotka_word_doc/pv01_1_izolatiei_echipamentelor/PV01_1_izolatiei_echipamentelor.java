package org.example.w_obrabotka_word_doc.pv01_1_izolatiei_echipamentelor;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.w_obrabotka_word_doc.z_common_elements.PostroenieStrok;
import org.example.w_obrabotka_word_doc.z_common_elements.PostroiteliTableSOsnovnimiDanami;
import org.example.w_obrabotka_word_doc.z_common_elements.PriborsTable;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.w_obrabotka_word_doc.z_common_elements.PostroenieStrok.sozdanie_stroki_v_document;
import static org.example.w_obrabotka_word_doc.z_common_elements.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;


public class PV01_1_izolatiei_echipamentelor {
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
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Condițiile climaterice la efectuarea măsurărilor", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Temperatura aerului _______ °С.   Umiditatea relativă a aerului _______ %.   ", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Necesitatea măsurării", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "profilactice", ParagraphAlignment.CENTER,
                false, false, false, 10);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "profilactice", ParagraphAlignment.CENTER,
                false, false, false, 10);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);

        PriborsTable.createPriborTable(doc, 1);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);
        PV01_1_PostroiteliTabl.createPV01_1_Table(doc,30);
    }


}

package org.example.pv_obrabotka_word_doc.pv03_2_conform_NAIE_6;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroiteliTableSOsnovnimiDanami;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.sozdanie_stroki_v_document;
import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;


public class Pv03_2_conform_NAIE_6 {
    public static void zapolnenie_protokola(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc,technicalReport);


        PostroenieStrok.sozdanie_stroki_s_tekstom(doc,"LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        Pv03_2_Postroiteli_Table.createMeasurementTable(doc, 30) ;
    }


}

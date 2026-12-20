package org.example.w_obrabotka_word_doc.g_petlea_faza_null;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.w_obrabotka_word_doc.z_sostavnie_elementy.PostroenieStrok;
import org.example.w_obrabotka_word_doc.z_sostavnie_elementy.PostroiteliTableSOsnovnimiDanami;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.w_obrabotka_word_doc.z_sostavnie_elementy.PostroenieStrok.sozdanie_stroki_v_document;
import static org.example.w_obrabotka_word_doc.z_sostavnie_elementy.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;


public class FazaNullStranita {
    public static void zapolnenie_protokola_faza_noli(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc,technicalReport);


        PostroenieStrok.sozdanie_stroki_s_tekstom(doc,"LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        PostroiteliTableFazaNull.createMeasurementTable(doc, 30) ;
    }


}

package org.example.w_obrabotka_word_doc.g_petlea_faza_null;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.w_obrabotka_word_doc.a_sostavnie_elementy.PostroiteliTableSOsnovnimiDanami;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.w_obrabotka_word_doc.a_sostavnie_elementy.PostroenieStrok.*;
import static org.example.w_obrabotka_word_doc.a_sostavnie_elementy.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;
import static org.example.w_obrabotka_word_doc.g_petlea_faza_null.PostroiteliTableFazaNull.createMeasurementTable;

public class FazaNullStranita {
    public static void zapolnenie_protokola_faza_noli(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc,technicalReport);


        sozdanie_stroki_s_tekstom(doc,"LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        createMeasurementTable(doc, 30) ;


    }


}

package org.example.w_obrabotka_word_doc.pv02_5_rezist_solului;

import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.example.w_obrabotka_word_doc.z_common_elements.PodpisiTable;
import org.example.w_obrabotka_word_doc.z_common_elements.PostroenieStrok;
import org.example.w_obrabotka_word_doc.z_common_elements.PostroiteliTableSOsnovnimiDanami;
import org.example.w_obrabotka_word_doc.z_common_elements.PriborsTable;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import static org.example.w_obrabotka_word_doc.z_common_elements.PostroenieStrok.sozdanie_stroki_v_document;
import static org.example.w_obrabotka_word_doc.z_common_elements.PostroenieStrok.sozdati_ciasti_stroki_v_stroke;


public class PV02_5__rezist_solului {
    public static void zapolnenie_protokola(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc, technicalReport);


        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 16);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "PROCES-VERBAL № _____", ParagraphAlignment.CENTER,
                true, false, false, 12);
        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "Măsurarea rezistenței specifice a solului", ParagraphAlignment.CENTER,
                true, false, false, 11);



        ///videleti v metod
        PostroenieStrok.extractedPogoda(doc,technicalReport);
        PostroenieStrok.extractedPricina(doc,technicalReport);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "1.\tMăsurările au fost efectuate cu mijloacele de măsurare:", ParagraphAlignment.CENTER,
                true, false, false, 11);


        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);

        PriborsTable.createPriborTable(doc, 1);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "2.\tRezultatele măsurărilor", ParagraphAlignment.CENTER,
                true, false, false, 11);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "", ParagraphAlignment.CENTER, false, false, false, 10);
        PV02_5_PostroiteliTabl.createTable(doc,3);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, " ", ParagraphAlignment.CENTER,
                true, false, false, 12);

        PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "CONCLUZIE Rezistența măsurată a prizei de pământ este in limita prevăzută de norme NE1-01: 2019 (Vezi tabelele X și 38).", ParagraphAlignment.LEFT,
                true, false, false, 10);

        PodpisiTable.createTable(doc,3);
    }


}

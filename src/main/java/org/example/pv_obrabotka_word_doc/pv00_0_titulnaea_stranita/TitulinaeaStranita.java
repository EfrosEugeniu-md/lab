package org.example.pv_obrabotka_word_doc.pv00_0_titulnaea_stranita;

import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok.*;

public class TitulinaeaStranita {

    public static void zapolnenie_titulinoi_strsniti_nr_1(XWPFDocument doc, OsnovnieDanie technicalReport) {

        sozdanie_stroki_s_tekstom(doc, "LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);
        sozdanie_stroki_s_tekstom(doc, "de măsurări și încercări electrice", ParagraphAlignment.CENTER,
                true, false, false, 16);
        sozdanie_stroki_s_tekstom(doc, technicalReport.getLaboratoryName(), ParagraphAlignment.CENTER,
                true, false, true, 16);
        sozdanie_stroki_s_tekstom(doc, "denumirea laboratorului electrotehnic", ParagraphAlignment.CENTER,
                false, false, false, 7);
        sozdanie_stroki_s_tekstom(doc, technicalReport.getLaboratoryAddress(), ParagraphAlignment.CENTER,
                false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc, "adresa, telefon", ParagraphAlignment.CENTER,
                false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc, null, ParagraphAlignment.CENTER,
                false, false, false, 12);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "valabilă până la    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratory_Valid_Do(), true, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc, "A P R O B   ", ParagraphAlignment.END,
                true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, null, ParagraphAlignment.CENTER, false, false, false, 5);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Director    ", true, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryDirector(), false, false, true, 12);

        sozdanie_stroki_s_tekstom(doc, null, ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " ______________________/ ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), false, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 36);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 36);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 36);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " RAPORT TEHNIC ", true, false, false, 22);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " nr.  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getReportNumber(), true, false, true, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " din  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                        .format(DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ro", "RO"))),
                true, false, true, 16);


        sozdanie_stroki_s_tekstom(doc, "cu privire la efectuarea măsurărilor și încercărilor", ParagraphAlignment.CENTER, true, false, false, 16);

        sozdanie_stroki_s_tekstom(doc, "de reglare-recepție și profilactice", ParagraphAlignment.CENTER, true, false, false, 16);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc, "PROPRIETAR:", ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, technicalReport.getEconomicAgentName() + ", " +
                        technicalReport.getEconomicAgentAddress() + ", " +
                        technicalReport.getEconomicAgentPhone()
                , ParagraphAlignment.CENTER, true, false, true, 16);
        sozdanie_stroki_s_tekstom(doc, "denumirea agentului economic şi/sau proprietarul instalației electrice;"
                + "adresa; tel;", ParagraphAlignment.CENTER, false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc, technicalReport.getEconomicAgentAdministratorName() + " - " +
                        technicalReport.getEconomicAgentAdministratorPosition()
                , ParagraphAlignment.CENTER, false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc, "numele administratorului, funcția", ParagraphAlignment.CENTER, false, false, false, 7);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "La solicitarea proprietarului/reprezentantului proprietarului au fost efectuate următoarele lucrări:"
                , ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "1. ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Verificarea continuității electrice dintre priza de pământ și instalațiile legate la pământ (X4).", false, false, true, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " proces-verbal nr. 13/1 din “01” decembrie 2026", false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "2. ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Verificarea continuității electrice dintre priza de pământ și instalațiile legate la pământ (X4).", false, false, true, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " proces-verbal nr. 13/1 din “01” decembrie 2026", false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "3. ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Verificarea continuității electrice dintre priza de pământ și instalațiile legate la pământ (X4).", false, false, true, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " proces-verbal nr. 13/1 din “01” decembrie 2026", false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "4. ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Verificarea continuității electrice dintre priza de pământ și instalațiile legate la pământ (X4).", false, false, true, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " proces-verbal nr. 13/1 din “01” decembrie 2026", false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);


        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc, "Măsurările şi încercările au fost efectuate de formația de lucru:"
                , ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "E. Efros – Șef de laborator"
                , ParagraphAlignment.END, false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc, ("numele, prenumele, funcția")
                , ParagraphAlignment.END, false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "E. Efros – Șef de laborator"
                , ParagraphAlignment.END, false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc, ("numele, prenumele, funcția")
                , ParagraphAlignment.END, false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);




        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc, "A primit: ______________2026_/____________________________________/______________ "
                , ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "                                           data primirii                             numele, prenumele şi funcția reprezentantului proprietarului                        semnătura"
                , ParagraphAlignment.LEFT, false, false, false, 8);


    }


    public static void zapolnenie_titulinoi_strsniti_nr_2(XWPFDocument doc, OsnovnieDanie technicalReport) {

        XWPFParagraph xwpfParagraph
                = sozdanie_stroki_v_document(doc, ParagraphAlignment.LEFT);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Nr. autorizației (dispoziţiei) de lucru  ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " 154  ", true, false, true, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, ",  admitent  ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " I. Cebotaru   ", true, false, true, 12);


        sozdanie_stroki_s_tekstom(doc, "                                                                                                                                       (numele, prenumele, funcția)"
                , ParagraphAlignment.LEFT, false, false, false, 8);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);


        sozdanie_stroki_s_tekstom(doc, "Tipul măsurărilor şi încercărilor:", ParagraphAlignment.LEFT, true, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "____________________ măsurări şi încercări _periodice______________________________ ", ParagraphAlignment.LEFT, false, true, true, 12);
        sozdanie_stroki_s_tekstom(doc, "                           (măsurări şi încercări de reglare-recepție sau periodice)", ParagraphAlignment.LEFT, false, false, false, 8);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "Caracteristica instalației electrice:", ParagraphAlignment.LEFT, true, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "__Categoria a instalației electrice II, modul de racordarea cablu, sistemul TN", ParagraphAlignment.LEFT, false, true, true, 12);
        sozdanie_stroki_s_tekstom(doc, "                                      Categoria (I; II; III), modul (LEA; cablu) şi sistemul (TN-C; TN-S; etc.) de alimentare;", ParagraphAlignment.LEFT, false, false, false, 8);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "___Corespunde cerințelor documentelor normativ-tehnice __________________________________", ParagraphAlignment.LEFT, false, true, true, 12);
        sozdanie_stroki_s_tekstom(doc, "                 Corespunderea instalației electrice documentației de proiect, precum și cerințelor documentelor normativ-tehnice;", ParagraphAlignment.LEFT, false, false, false, 8);


        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "___ Sigurante fuzibile ПН-2 Inom=100 A,  învelișurilor cablurilor corespunde cerințelor                ____", ParagraphAlignment.LEFT, false, true, true, 12);
        sozdanie_stroki_s_tekstom(doc, "                Clasa de pericol de incendiu-explozie, tipul aparatului de protecție contra curenților de scurtcircuit, corespunderea învelișurilor cablurilor conform clasei funcționale", ParagraphAlignment.LEFT, false, false, false, 8);


        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "____ Сerințelor de securitate сorespunde                _______________________________________", ParagraphAlignment.LEFT, false, true, true, 12);
        sozdanie_stroki_s_tekstom(doc, "                             Respectarea cerințelor de securitate; etc.", ParagraphAlignment.LEFT, false, false, false, 8);


        sozdanie_stroki_s_tekstom(doc, "Procesele verbale și schema instalației electrice sunt anexate pe _11_ foi.", ParagraphAlignment.LEFT, true, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "Neajunsurile depistate:", ParagraphAlignment.LEFT, true, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "S-au înlăturat în procesul efectuarii lucrărilor.", ParagraphAlignment.LEFT, false, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "Recomandări: ", ParagraphAlignment.LEFT, true, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "___Se recomanda expluatarea IE strict conform DNT in vigoare______________________________", ParagraphAlignment.LEFT, false, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "Concluzii: ", ParagraphAlignment.LEFT, true, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "_ Instalația electrică se exploateze în strictă conformitate cu cerințele DNT.", ParagraphAlignment.LEFT, false, true, true, 12);

        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "Șeful laboratorului electrotehnic:      /________E. Efros__________/______________ "
                , ParagraphAlignment.LEFT, true, false, true, 12);

        sozdanie_stroki_s_tekstom(doc, "                                                                                                                                 numele,  prenumele                              semnătura    "
                , ParagraphAlignment.LEFT, false, false, false, 8);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);
        sozdanie_stroki_s_tekstom(doc, "               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "A primit: ______________2026_/____________________________________/______________ "
                , ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc, "                                           data primirii                             numele, prenumele şi funcția reprezentantului proprietarului                        semnătura"
                , ParagraphAlignment.LEFT, false, false, false, 8);
    }
}





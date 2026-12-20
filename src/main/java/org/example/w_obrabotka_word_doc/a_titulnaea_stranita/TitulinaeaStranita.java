package org.example.w_obrabotka_word_doc.a_titulnaea_stranita;

import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import static org.example.w_obrabotka_word_doc.z_sostavnie_elementy.PostroenieStrok.*;

public class TitulinaeaStranita {

    public static void zapolnenie_titulinoi_strsniti_nr_1(XWPFDocument doc,OsnovnieDanie technicalReport) {

        sozdanie_stroki_s_tekstom(doc,"LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);
        sozdanie_stroki_s_tekstom(doc,"de măsurări și încercări electrice", ParagraphAlignment.CENTER,
                true, false, false, 16);
        sozdanie_stroki_s_tekstom(doc,technicalReport.getLaboratoryName(), ParagraphAlignment.CENTER,
                true, false, true, 16);
        sozdanie_stroki_s_tekstom(doc,"denumirea laboratorului electrotehnic", ParagraphAlignment.CENTER,
                false, false, false, 7);
        sozdanie_stroki_s_tekstom(doc,technicalReport.getLaboratoryAddress(), ParagraphAlignment.CENTER,
                false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc,"adresa, telefon", ParagraphAlignment.CENTER,
                false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER,
                false, false, false, 12);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "valabilă până la    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratory_Valid_Do(), true, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc,"A P R O B   ", ParagraphAlignment.END,
                true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER, false, false, false, 5);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Director    ", true, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryDirector(), false, false, true, 12);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " ______________________/ ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), false, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */
        sozdanie_stroki_s_tekstom(doc,"               ", ParagraphAlignment.CENTER, false, false, false, 36);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " RAPORT TEHNIC ", true, false, false, 22);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " nr.  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getReportNumber(), true, false, true, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " din  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                        .format(DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ro", "RO"))),
                true, false, true, 16);


        sozdanie_stroki_s_tekstom(doc,"cu privire la efectuarea măsurărilor și încercărilor", ParagraphAlignment.CENTER, true, false, false, 16);

        sozdanie_stroki_s_tekstom(doc,"de reglare-recepție și profilactice", ParagraphAlignment.CENTER, true, false, false, 16);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc,"PROPRIETAR:", ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,"               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,technicalReport.getEconomicAgentName() + ", " +
                        technicalReport.getEconomicAgentAddress() + ", " +
                        technicalReport.getEconomicAgentPhone()
                , ParagraphAlignment.CENTER, true, false, true, 16);
        sozdanie_stroki_s_tekstom(doc,"denumirea agentului economic şi/sau proprietarul instalației electrice;"
                + "adresa; tel;", ParagraphAlignment.CENTER, false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc,technicalReport.getEconomicAgentAdministratorName() + " - " +
                        technicalReport.getEconomicAgentAdministratorPosition()
                , ParagraphAlignment.CENTER, false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc,"numele administratorului, funcția", ParagraphAlignment.CENTER, false, false, false, 7);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */


//
//            addBold(doc, "PROPRIETAR:");
//
//            addParagraph(doc,
//                    data.objectDescription() + ", "
//                            + data.objectAddress()
//                            + ", NLC " + data.nlc());
//
//            addSmall(doc,
//                    "denumirea agentului economic şi/sau proprietarul instalației electrice; "
//                            + "adresa; tel;");
//
//            addParagraph(doc, data.ownerName());
//
//            addSmall(doc,
//                    "numele administratorului, funcția");
//
//            if (notEmpty(data.administratorName())) {
//                addParagraph(doc,
//                        data.administratorName() + " "
//                                + data.administratorPosition());
//            }
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // MEASUREMENTS
//            // =================================================
//
//            addBold(doc,
//                    "La solicitarea proprietarului/reprezentantului "
//                            + "proprietarului au fost efectuate următoarele lucrări:");
//
//            int index = 1;
//
//            if (data.measurements() != null) {
//
//                for (Measurement measurement : data.measurements()) {
//
//                    addParagraph(doc,
//                            index + ". " + measurement.description()
//                                    + ". proces-verbal nr. "
//                                    + measurement.protocolNumber()
//                                    + " din " + measurement.protocolDate());
//
//                    index++;
//                }
//            }
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // WORKING TEAM
//            // =================================================
//
//            addBold(doc,
//                    "Măsurările şi încercările au fost efectuate "
//                            + "de formația de lucru:");
//
//            if (data.teamMembers() != null) {
//
//                for (TeamMember member : data.teamMembers()) {
//
//                    addParagraph(doc,
//                            member.name() + " – " + member.position());
//                }
//            }
//
//            addSmall(doc,
//                    "(numele, prenumele, funcția)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // RECEIVED BY CUSTOMER
//            // =================================================
//
//            addParagraph(doc,
//                    "A primit: __________________ "
//                            + data.receivedDate()
//                            + " / " + data.receivedBy()
//                            + " / __________________");
//
//            addSmall(doc,
//                    "data primirii                 "
//                            + "numele, prenumele şi funcția reprezentantului proprietarului"
//                            + "                 semnătura");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // WORK AUTHORIZATION
//            // =================================================
//
//            addParagraph(doc,
//                    "Nr. autorizației (dispoziţiei) de lucru "
//                            + data.workAuthorizationNumber()
//                            + ", admitent " + data.admittingPerson());
//
//            addSmall(doc, "(numele, prenumele, funcția)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // MEASUREMENT TYPE
//            // =================================================
//
//            addBold(doc, "Tipul măsurărilor şi încercărilor:");
//
//            addParagraph(doc, data.measurementType());
//
//            addSmall(doc,
//                    "(măsurări şi încercări de reglare-recepție "
//                            + "sau periodice)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // ELECTRICAL INSTALLATION
//            // =================================================
//
//            addBold(doc, "Caracteristica instalației electrice:");
//
//            addParagraph(doc,
//                    "Categoria a instalației electrice "
//                            + data.installationCategory()
//                            + ", modul de racordarea "
//                            + data.connectionType()
//                            + ", sistemul "
//                            + data.groundingSystem());
//
//            addSmall(doc,
//                    "Categoria (I; II; III), modul (LEA; cablu) "
//                            + "şi sistemul (TN-C; TN-S; etc.) de alimentare;");
//
//            addParagraph(doc, data.normativeCompliance());
//
//            addSmall(doc,
//                    "Corespunderea instalației electrice documentației de proiect, "
//                            + "precum și cerințelor documentelor normativ-tehnice;");
//
//            addParagraph(doc, data.protectiveEquipment());
//
//            addSmall(doc,
//                    "Clasa de pericol de incendiu-explozie, tipul aparatului "
//                            + "de protecție contra curenților de scurtcircuit, "
//                            + "corespunderea învelișurilor cablurilor conform "
//                            + "clasei funcționale");
//
//            addParagraph(doc, data.safetyCompliance());
//
//            addSmall(doc,
//                    "Respectarea cerințelor de securitate; etc.");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // ANNEXES
//            // =================================================
//
//            addBold(doc,
//                    "Procesele verbale și schema instalației electrice "
//                            + "sunt anexate pe "
//                            + data.annexSheets() + " foi.");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // DEFICIENCIES
//            // =================================================
//
//            addBold(doc, "Neajunsurile depistate:");
//
//            addItalicParagraph(doc, data.deficiencies());
//
//            addSmall(doc,
//                    "(se notează, cu referire la punctul documentului "
//                            + "normativ-tehnic, toate neajunsurile depistate "
//                            + "în rezultatul inspectării vizuale, măsurărilor "
//                            + "și încercărilor)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // RECOMMENDATIONS
//            // =================================================
//
//            addBold(doc, "Recomandări:");
//
//            addItalicParagraph(doc, data.recommendations());
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // CONCLUSIONS
//            // =================================================
//
//            addBold(doc, "Concluzii:");
//
//            addItalicParagraph(doc, data.conclusions());
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // SIGNATURES
//            // =================================================
//
//            addParagraph(doc,
//                    "Șeful laboratorului electrotehnic:     / "
//                            + data.laboratoryHead()
//                            + " / __________________");
//
//            addSmall(doc,
//                    "numele, prenumele                         semnătura");
//
//            addBlank(doc, 1);
//
//            addParagraph(doc,
//                    "A primit: ______________ "
//                            + data.receivedDate()
//                            + " / " + data.customerSignatureName()
//                            + " / ______________");
//
//            addSmall(doc,
//                    "data primirii                 "
//                            + "numele, prenumele şi funcția reprezentantului proprietarului"
//                            + "                 semnătura");

    }


    public static void zapolnenie_titulinoi_strsniti_nr_2(XWPFDocument doc,OsnovnieDanie technicalReport) {

        sozdanie_stroki_s_tekstom(doc,"LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);
        sozdanie_stroki_s_tekstom(doc,"de măsurări și încercări electrice", ParagraphAlignment.CENTER,
                true, false, false, 16);
        sozdanie_stroki_s_tekstom(doc,technicalReport.getLaboratoryName(), ParagraphAlignment.CENTER,
                true, false, true, 16);
        sozdanie_stroki_s_tekstom(doc,"denumirea laboratorului electrotehnic", ParagraphAlignment.CENTER,
                false, false, false, 7);
        sozdanie_stroki_s_tekstom(doc,technicalReport.getLaboratoryAddress(), ParagraphAlignment.CENTER,
                false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc,"adresa, telefon", ParagraphAlignment.CENTER,
                false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER,
                false, false, false, 12);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "valabilă până la    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratory_Valid_Do(), true, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc,"A P R O B   ", ParagraphAlignment.END,
                true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER, false, false, false, 5);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, "Director    ", true, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getLaboratoryDirector(), false, false, true, 12);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " ______________________/ ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), false, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */
        sozdanie_stroki_s_tekstom(doc,"               ", ParagraphAlignment.CENTER, false, false, false, 36);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " RAPORT TEHNIC ", true, false, false, 22);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " nr.  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, technicalReport.getReportNumber(), true, false, true, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, " din  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                        .format(DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ro", "RO"))),
                true, false, true, 16);


        sozdanie_stroki_s_tekstom(doc,"cu privire la efectuarea măsurărilor și încercărilor", ParagraphAlignment.CENTER, true, false, false, 16);

        sozdanie_stroki_s_tekstom(doc,"de reglare-recepție și profilactice", ParagraphAlignment.CENTER, true, false, false, 16);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc,"PROPRIETAR:", ParagraphAlignment.LEFT, true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,"               ", ParagraphAlignment.CENTER, false, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,technicalReport.getEconomicAgentName() + ", " +
                        technicalReport.getEconomicAgentAddress() + ", " +
                        technicalReport.getEconomicAgentPhone()
                , ParagraphAlignment.CENTER, true, false, true, 16);
        sozdanie_stroki_s_tekstom(doc,"denumirea agentului economic şi/sau proprietarul instalației electrice;"
                + "adresa; tel;", ParagraphAlignment.CENTER, false, false, false, 7);

        sozdanie_stroki_s_tekstom(doc,technicalReport.getEconomicAgentAdministratorName() + " - " +
                        technicalReport.getEconomicAgentAdministratorPosition()
                , ParagraphAlignment.CENTER, false, false, true, 12);
        sozdanie_stroki_s_tekstom(doc,"numele administratorului, funcția", ParagraphAlignment.CENTER, false, false, false, 7);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */


//
//            addBold(doc, "PROPRIETAR:");
//
//            addParagraph(doc,
//                    data.objectDescription() + ", "
//                            + data.objectAddress()
//                            + ", NLC " + data.nlc());
//
//            addSmall(doc,
//                    "denumirea agentului economic şi/sau proprietarul instalației electrice; "
//                            + "adresa; tel;");
//
//            addParagraph(doc, data.ownerName());
//
//            addSmall(doc,
//                    "numele administratorului, funcția");
//
//            if (notEmpty(data.administratorName())) {
//                addParagraph(doc,
//                        data.administratorName() + " "
//                                + data.administratorPosition());
//            }
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // MEASUREMENTS
//            // =================================================
//
//            addBold(doc,
//                    "La solicitarea proprietarului/reprezentantului "
//                            + "proprietarului au fost efectuate următoarele lucrări:");
//
//            int index = 1;
//
//            if (data.measurements() != null) {
//
//                for (Measurement measurement : data.measurements()) {
//
//                    addParagraph(doc,
//                            index + ". " + measurement.description()
//                                    + ". proces-verbal nr. "
//                                    + measurement.protocolNumber()
//                                    + " din " + measurement.protocolDate());
//
//                    index++;
//                }
//            }
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // WORKING TEAM
//            // =================================================
//
//            addBold(doc,
//                    "Măsurările şi încercările au fost efectuate "
//                            + "de formația de lucru:");
//
//            if (data.teamMembers() != null) {
//
//                for (TeamMember member : data.teamMembers()) {
//
//                    addParagraph(doc,
//                            member.name() + " – " + member.position());
//                }
//            }
//
//            addSmall(doc,
//                    "(numele, prenumele, funcția)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // RECEIVED BY CUSTOMER
//            // =================================================
//
//            addParagraph(doc,
//                    "A primit: __________________ "
//                            + data.receivedDate()
//                            + " / " + data.receivedBy()
//                            + " / __________________");
//
//            addSmall(doc,
//                    "data primirii                 "
//                            + "numele, prenumele şi funcția reprezentantului proprietarului"
//                            + "                 semnătura");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // WORK AUTHORIZATION
//            // =================================================
//
//            addParagraph(doc,
//                    "Nr. autorizației (dispoziţiei) de lucru "
//                            + data.workAuthorizationNumber()
//                            + ", admitent " + data.admittingPerson());
//
//            addSmall(doc, "(numele, prenumele, funcția)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // MEASUREMENT TYPE
//            // =================================================
//
//            addBold(doc, "Tipul măsurărilor şi încercărilor:");
//
//            addParagraph(doc, data.measurementType());
//
//            addSmall(doc,
//                    "(măsurări şi încercări de reglare-recepție "
//                            + "sau periodice)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // ELECTRICAL INSTALLATION
//            // =================================================
//
//            addBold(doc, "Caracteristica instalației electrice:");
//
//            addParagraph(doc,
//                    "Categoria a instalației electrice "
//                            + data.installationCategory()
//                            + ", modul de racordarea "
//                            + data.connectionType()
//                            + ", sistemul "
//                            + data.groundingSystem());
//
//            addSmall(doc,
//                    "Categoria (I; II; III), modul (LEA; cablu) "
//                            + "şi sistemul (TN-C; TN-S; etc.) de alimentare;");
//
//            addParagraph(doc, data.normativeCompliance());
//
//            addSmall(doc,
//                    "Corespunderea instalației electrice documentației de proiect, "
//                            + "precum și cerințelor documentelor normativ-tehnice;");
//
//            addParagraph(doc, data.protectiveEquipment());
//
//            addSmall(doc,
//                    "Clasa de pericol de incendiu-explozie, tipul aparatului "
//                            + "de protecție contra curenților de scurtcircuit, "
//                            + "corespunderea învelișurilor cablurilor conform "
//                            + "clasei funcționale");
//
//            addParagraph(doc, data.safetyCompliance());
//
//            addSmall(doc,
//                    "Respectarea cerințelor de securitate; etc.");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // ANNEXES
//            // =================================================
//
//            addBold(doc,
//                    "Procesele verbale și schema instalației electrice "
//                            + "sunt anexate pe "
//                            + data.annexSheets() + " foi.");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // DEFICIENCIES
//            // =================================================
//
//            addBold(doc, "Neajunsurile depistate:");
//
//            addItalicParagraph(doc, data.deficiencies());
//
//            addSmall(doc,
//                    "(se notează, cu referire la punctul documentului "
//                            + "normativ-tehnic, toate neajunsurile depistate "
//                            + "în rezultatul inspectării vizuale, măsurărilor "
//                            + "și încercărilor)");
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // RECOMMENDATIONS
//            // =================================================
//
//            addBold(doc, "Recomandări:");
//
//            addItalicParagraph(doc, data.recommendations());
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // CONCLUSIONS
//            // =================================================
//
//            addBold(doc, "Concluzii:");
//
//            addItalicParagraph(doc, data.conclusions());
//
//            addBlank(doc, 1);
//
//            // =================================================
//            // SIGNATURES
//            // =================================================
//
//            addParagraph(doc,
//                    "Șeful laboratorului electrotehnic:     / "
//                            + data.laboratoryHead()
//                            + " / __________________");
//
//            addSmall(doc,
//                    "numele, prenumele                         semnătura");
//
//            addBlank(doc, 1);
//
//            addParagraph(doc,
//                    "A primit: ______________ "
//                            + data.receivedDate()
//                            + " / " + data.customerSignatureName()
//                            + " / ______________");
//
//            addSmall(doc,
//                    "data primirii                 "
//                            + "numele, prenumele şi funcția reprezentantului proprietarului"
//                            + "                 semnătura");

    }

}



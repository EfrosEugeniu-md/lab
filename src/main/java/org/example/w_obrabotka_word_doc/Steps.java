package org.example.w_obrabotka_word_doc;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import static org.example.w_obrabotka_word_doc.PostroiteliTableFazaNull.createMeasurementTable;

public class Steps {





    public static void nastroikaWordDokumenta(XWPFDocument doc)

 {
        // Page settings
        var settings = doc.getDocument().getBody().addNewSectPr();
        var pageSize = settings.addNewPgSz();

        pageSize.setW(11906);
        pageSize.setH(16838);

        var margins = settings.addNewPgMar();
        margins.setTop(650);
        margins.setBottom(650);
        margins.setLeft(850);
        margins.setRight(850);

        // Default font
        doc.createStyles();
    }

    public static void zapolnenie_titulinoi_strsniti(XWPFDocument doc,OsnovnieDanie technicalReport) {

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
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, "valabilă până la    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, technicalReport.getLaboratory_Valid_Do(), true, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */

        sozdanie_stroki_s_tekstom(doc,"A P R O B   ", ParagraphAlignment.END,
                true, false, false, 12);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER, false, false, false, 5);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, "Director    ", true, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, technicalReport.getLaboratoryDirector(), false, false, true, 12);

        sozdanie_stroki_s_tekstom(doc,null, ParagraphAlignment.CENTER, false, false, false, 12);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.END);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, " ______________________/ ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
                .format(DateTimeFormatter.ofPattern("dd.MM.yyyy")), false, false, true, 12);

        /*                 ++++++++++++++++++++++++++++++++++++++++++++++++++++++++++                                                                           */
        sozdanie_stroki_s_tekstom(doc,"               ", ParagraphAlignment.CENTER, false, false, false, 36);

        xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, " RAPORT TEHNIC ", true, false, false, 22);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, " nr.  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, technicalReport.getReportNumber(), true, false, true, 16);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, " din  ", true, false, false, 16);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, LocalDate.parse(technicalReport.getReportApprovalDate().toString())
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

    public static void zapolnenie_protokola_faza_noli(XWPFDocument doc, OsnovnieDanie technicalReport) {

        PostroiteliTableSOsnovnimiDanami.createHeader(doc,technicalReport);


        sozdanie_stroki_s_tekstom(doc,"LABORATORUL ELECTROTEHNIC", ParagraphAlignment.CENTER,
                true, false, false, 16);

        XWPFParagraph xwpfParagraph = sozdanie_stroki_v_document(doc,ParagraphAlignment.CENTER);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, "Autorizația cu privire la laboratorul electrotehnic nr.    ", false, false, false, 12);
        sozdati_ciasti_stroki_v_stroke(doc,xwpfParagraph, technicalReport.getLaboratoryNumber(), true, false, true, 12);

        createMeasurementTable(doc, 30) ;


        }



    public static void createFeeders(XWPFDocument doc, int count) throws IOException, InvalidFormatException {

        List<PostroiteliShem.Feeder> feeders = new ArrayList<>();

        for (int i = 0; i < count; i++) {

            feeders.add(new PostroiteliShem.Feeder(
                    "QF1 32A",
                    "ВВГнг 3x2.5",
                    "25 м"
            ));
        }
// Вставка схемы в существующий документ
        PostroiteliShem.insertDiagram(
                doc,
                feeders
        );
        return ;
    }
        public void ggggg(XWPFDocument doc) throws IOException, InvalidFormatException {
            List<PostroiteliShem.Feeder> feeders =
                    List.of(

                            new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ), new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            ),
                            new PostroiteliShem.Feeder(
                                    "QF1 32A",
                                    "ВВГнг 3x2.5",
                                    "25 м"
                            )


                    );

// Вставка схемы в существующий документ
            PostroiteliShem.insertDiagram(
                    doc,
                    feeders
            );
        }

    public static Path sozdatiISohranitiFail(XWPFDocument doc, String outputFolder, String fileName) throws IOException {
        Path folder = Path.of(outputFolder);
        Files.createDirectories(folder);

        if (!fileName.toLowerCase().endsWith(".docx")) {
            fileName += ".docx";
        }

        Path output = folder.resolve(fileName);
        try (OutputStream out = Files.newOutputStream(output)) {
            doc.write(out);
        }
        return output;
    }

    private static void sozdanie_stroki_s_tekstom(XWPFDocument doc, String text, ParagraphAlignment paragraphAlignment, boolean bold, boolean italic, boolean underline, int fontSize) {
        XWPFParagraph paragraph = doc.createParagraph();

        paragraph.setAlignment(paragraphAlignment);
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);
        paragraph.setSpacingBetween(1.0);
        paragraph.setSpacingLineRule(LineSpacingRule.AUTO);

        XWPFRun run = paragraph.createRun();

        run.setFontFamily("Times New Roman");
        run.setFontSize(fontSize);
        run.setBold(bold);
        run.setItalic(italic);
        run.setUnderline(underline
                ? UnderlinePatterns.SINGLE
                : UnderlinePatterns.NONE);
        run.setText(text == null ? "" : text);
    }

    private static XWPFParagraph sozdanie_stroki_v_document(XWPFDocument doc, ParagraphAlignment paragraphAlignment) {
        return sozdanie_stroki_v_document(doc,
                paragraphAlignment, 0, 0
        );
    }

    private static XWPFParagraph sozdanie_stroki_v_document(XWPFDocument doc, ParagraphAlignment paragraphAlignment, int probel_vperedi, int probel_szadi) {
        XWPFParagraph paragraph = doc.createParagraph();

        paragraph.setAlignment(paragraphAlignment);
        paragraph.setSpacingBefore(probel_vperedi);
        paragraph.setSpacingAfter(probel_szadi);
        paragraph.setSpacingBetween(1.0);
        paragraph.setSpacingLineRule(LineSpacingRule.AUTO);

        return paragraph;
    }

    private static XWPFRun sozdati_ciasti_stroki_v_stroke(XWPFDocument doc,XWPFParagraph stroka, String text_podstroki, boolean bold_jirnii, boolean italic_naklonii, boolean underline_podcerkivanie, int fontSize_razmer) {
        XWPFRun pod_stroka = stroka.createRun();

        pod_stroka.setFontFamily("Times New Roman");
        pod_stroka.setFontSize(fontSize_razmer);
        pod_stroka.setBold(bold_jirnii);
        pod_stroka.setItalic(italic_naklonii);
        pod_stroka.setUnderline(underline_podcerkivanie
                ? UnderlinePatterns.SINGLE
                : UnderlinePatterns.NONE);
        pod_stroka.setText(text_podstroki == null ? "" : text_podstroki);
        return pod_stroka;
    }

    private void sozdati_razriv_stranit(XWPFDocument doc) {
        doc.createParagraph()
                .createRun()
                .addBreak(BreakType.PAGE);
    }
}



package org.example.wordPress;


import org.apache.poi.xwpf.usermodel.*;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;
import org.example.proces_verbal.draw.WordSectionFooter;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;

import java.math.BigInteger;
import java.nio.file.Path;

public class ProcessVerbalForPrint {

    public static void generatiaFailaWordDleaPeciati(
            OsnovnieDanie technicalReport,
            String outputFolder,
            String fileName
    ) throws Exception {

        try (XWPFDocument doc = new XWPFDocument()) {

            Steps steps = new Steps(doc);

            steps.nastroikaWordDokumenta();

            steps.zapolnenie_titulinoi_strsniti(technicalReport);

            doc.createParagraph().createRun().addBreak(BreakType.PAGE);

            steps.zapolnenie_protokola_faza_noli(technicalReport);

            doc.createParagraph().createRun().addBreak(BreakType.PAGE);

            CTSectPr sectPr = doc.getDocument()
                    .getBody()
                    .getSectPr();

            sectPr.addNewPgNumType()
                    .setStart(BigInteger.ONE);
            WordSectionFooter.addFooter(
                    doc,
                    "Laboratorul electrotehnic ELCOM-LUX"
            );
            steps.createFeeders(10);
            steps.createFeeders(9);
            steps.createFeeders(8);
            steps.createFeeders(7);
            steps.createFeeders(6);

            Path output = steps.sozdatiISohranitiFail(outputFolder, fileName);

            System.out.println(
                    "Word document created: " + output.toAbsolutePath());
        }
    }

    private void sozdati_razriv_stranit() {

    }
}

package org.example.wordPress;


import org.apache.poi.xwpf.usermodel.*;
import org.example.model.baza.TechnicalReport;

import java.nio.file.Path;

public class ProcessVerbalForPrint {

    public static void generatiaFailaWordDleaPeciati(
            TechnicalReport technicalReport,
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

            steps.ggggg();
            steps.ggggg(); steps.ggggg(); steps.ggggg(); steps.ggggg();

            Path output = steps.sozdatiISohranitiFail(outputFolder, fileName);

            System.out.println(
                    "Word document created: " + output.toAbsolutePath());
        }
    }

    private void sozdati_razriv_stranit() {

    }
}

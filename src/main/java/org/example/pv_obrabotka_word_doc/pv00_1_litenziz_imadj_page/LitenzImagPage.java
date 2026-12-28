package org.example.pv_obrabotka_word_doc.pv00_1_litenziz_imadj_page;

import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.*;
import org.example.Main;

import java.io.InputStream;

public class LitenzImagPage {
    public static XWPFParagraph addImage(XWPFDocument doc) {

        try (InputStream is = Main.class
                .getResourceAsStream("/images/logo_128.png")) {

            if (is == null) {
                throw new RuntimeException("Рисунок не найден!");
            }

            XWPFParagraph paragraph = doc.createParagraph();
            paragraph.setAlignment(ParagraphAlignment.CENTER);

            XWPFRun run = paragraph.createRun();

            run.addPicture(
                    is,
                    Document.PICTURE_TYPE_PNG,
                    "logo.png",
                    Units.toEMU(500),
                    Units.toEMU(730)
            );

            return paragraph;

        } catch (Exception e) {
            throw new RuntimeException("Ошибка добавления рисунка", e);
        }
    }
}


package org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem;

import org.apache.poi.common.usermodel.PictureType;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.*;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroenieStrok;
import org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSeti;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;

import java.io.ByteArrayInputStream;
import java.io.IOException;

import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_2_ConvertSvgToPng.*;
import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_3_DrawDiagram.drawDiagram;
import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_3_DrawDiagram.getImageWidth;

public class PS0_1_PostroiteliShem {

    // =====================================================
    // 1. CONFIGURATION
    // =====================================================

     public static final int MARGIN = 80;

     static final int FEEDER_SPACING = 180;

     static final int TOP_Y = 40;

     static final int BUS_Y = 350;

     static final int BOTTOM_Y = 650;

    public static final int IMAGE_HEIGHT = 720;

    // Black line thickness in SVG units
    public static final double LINE_WIDTH = 1.5;

    public static final int LABEL_FONT_SIZE = 25;

    public static final int SMALL_FONT_SIZE = 19;

    // A4 portrait, margins 2 cm
    private static final double MAX_WIDTH_POINTS = 482;

    // Maximum height for one diagram
    private static final double MAX_HEIGHT_POINTS = 350;

    // PNG quality: 4x
    private static final float PNG_SCALE = 4.0f;



    public static void zapolnenie_shem(XWPFDocument doc, OsnovnieDanie osnovnieDanie, ElectroSeti electroSeti) throws IOException, InvalidFormatException {

        for(ElectroSeti.Scit feeders: electroSeti.scitList){
            PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "nacealo ", ParagraphAlignment.CENTER,
                    true, false, false, 16);

            PS0_1_PostroiteliShem.insertDiagram(
                    doc,
                    feeders
            );

            PostroenieStrok.sozdanie_stroki_s_tekstom(doc, "conec ", ParagraphAlignment.CENTER,
                    true, false, false, 16);
        }
    }

    public static void insertDiagram(
            XWPFDocument doc,
            ElectroSeti.Scit feeders
    ) throws IOException, InvalidFormatException {

        if (doc == null) {
            throw new IllegalArgumentException(
                    "Word document is required");
        }

        if (feeders == null || feeders.liniaList().isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one feeder is required");
        }

        // Generate SVG
        String svg = drawDiagram(feeders.liniaList());

        int imageWidth = getImageWidth(feeders.liniaList().size());

        // Convert SVG to high-resolution PNG
        byte[] pngBytes = convertSvgToPng(
                svg,
                imageWidth,
                IMAGE_HEIGHT,
                PNG_SCALE
        );

        // Calculate image dimensions in Word
        double scale = Math.min(
                MAX_WIDTH_POINTS / imageWidth,
                MAX_HEIGHT_POINTS / IMAGE_HEIGHT
        );

        double widthPoints = imageWidth * scale;
        double heightPoints = IMAGE_HEIGHT * scale;

        int widthEMU = Units.toEMU(widthPoints);
        int heightEMU = Units.toEMU(heightPoints);

        // Create paragraph
        XWPFParagraph paragraph = doc.createParagraph();

        paragraph.setAlignment(ParagraphAlignment.CENTER);

        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        paragraph.setIndentationLeft(0);
        paragraph.setIndentationRight(0);

       // paragraph.setKeepLinesTogether(true);

        XWPFRun run = paragraph.createRun();

        // Insert PNG
        run.addPicture(
                new ByteArrayInputStream(pngBytes),
                PictureType.PNG,
                "electrical-diagram.png",
                widthEMU,
                heightEMU
        );
    }
}

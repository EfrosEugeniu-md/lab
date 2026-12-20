
package org.example.w_obrabotka_word_doc.h_postroenie_shem;

import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;

import org.apache.poi.common.usermodel.PictureType;
import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.util.Units;
import org.apache.poi.xwpf.usermodel.*;
import org.example.w_obrabotka_word_doc.b_titulnaea_stranita.TitulinaeaStranita;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class PostroiteliShem {

    // =====================================================
    // 1. CONFIGURATION
    // =====================================================

    private static final int MARGIN = 80;

    private static final int FEEDER_SPACING = 180;

    private static final int TOP_Y = 40;

    private static final int BUS_Y = 350;

    private static final int BOTTOM_Y = 650;

    private static final int IMAGE_HEIGHT = 720;

    // Black line thickness in SVG units
    private static final double LINE_WIDTH = 1.5;

    private static final int LABEL_FONT_SIZE = 25;

    private static final int SMALL_FONT_SIZE = 19;

    // A4 portrait, margins 2 cm
    private static final double MAX_WIDTH_POINTS = 482;

    // Maximum height for one diagram
    private static final double MAX_HEIGHT_POINTS = 350;

    // PNG quality: 4x
    private static final float PNG_SCALE = 4.0f;


    // =====================================================
    // 2. FEEDER MODEL
    // =====================================================



    public record Feeder(
            String breaker,
            String cable,
            String length
    ) {

        public Feeder {

            if (breaker == null || breaker.isBlank()) {
                throw new IllegalArgumentException(
                        "Breaker designation is required");
            }

            if (cable == null || cable.isBlank()) {
                throw new IllegalArgumentException(
                        "Cable designation is required");
            }

            if (length == null) {
                length = "";
            }
        }
    }

    public static void zapolnenie_shem(XWPFDocument doc) throws IOException, InvalidFormatException {
        createFeeders(doc,10);
        createFeeders(doc,9);
        createFeeders(doc,8);
        createFeeders(doc,7);
        createFeeders(doc,6);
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



    // =====================================================
    // 3. INSERT DIAGRAM INTO WORD
    // =====================================================

    public static void insertDiagram(
            XWPFDocument document,
            List<Feeder> feeders
    ) throws IOException, InvalidFormatException {

        if (document == null) {
            throw new IllegalArgumentException(
                    "Word document is required");
        }

        if (feeders == null || feeders.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one feeder is required");
        }

        // Generate SVG
        String svg = drawDiagram(feeders);

        int imageWidth = getImageWidth(feeders.size());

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
        XWPFParagraph paragraph = document.createParagraph();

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


    // =====================================================
    // 4. CONVERT SVG TO PNG
    // =====================================================

    private static byte[] convertSvgToPng(
            String svg,
            int width,
            int height,
            float scale
    ) throws IOException {

        PNGTranscoder transcoder = new PNGTranscoder();

        transcoder.addTranscodingHint(
                PNGTranscoder.KEY_WIDTH,
                width * scale
        );

        transcoder.addTranscodingHint(
                PNGTranscoder.KEY_HEIGHT,
                height * scale
        );

        try (
                ByteArrayInputStream input =
                        new ByteArrayInputStream(
                                svg.getBytes(StandardCharsets.UTF_8)
                        );

                ByteArrayOutputStream output =
                        new ByteArrayOutputStream()
        ) {

            transcoder.transcode(
                    new TranscoderInput(input),
                    new TranscoderOutput(output)
            );

            return output.toByteArray();

        } catch (Exception e) {

            throw new IOException(
                    "Failed to convert SVG to PNG",
                    e
            );
        }
    }


    // =====================================================
    // 5. DRAW DIAGRAM
    // =====================================================

    public static String drawDiagram(
            List<Feeder> feeders
    ) {

        if (feeders == null || feeders.isEmpty()) {
            throw new IllegalArgumentException(
                    "At least one feeder is required");
        }

        int count = feeders.size();

        int imageWidth = getImageWidth(count);

        StringBuilder svg = new StringBuilder();

        svg.append("""
                <?xml version="1.0" encoding="UTF-8"?>
                """);

        svg.append("""
                <svg xmlns="http://www.w3.org/2000/svg"
                """);

        svg.append(" width=\"").append(imageWidth).append("\"");

        svg.append(" height=\"").append(IMAGE_HEIGHT).append("\"");

        svg.append(" viewBox=\"0 0 ")
                .append(imageWidth)
                .append(" ")
                .append(IMAGE_HEIGHT)
                .append("\">");

        // White background
        svg.append("<rect width=\"100%\" height=\"100%\" fill=\"white\"/>");

        // Drawing style
        svg.append("<g fill=\"none\" ");
        svg.append("stroke=\"#000000\" ");
        svg.append("stroke-width=\"").append(LINE_WIDTH).append("\" ");
        svg.append("stroke-linecap=\"butt\" ");
        svg.append("stroke-linejoin=\"miter\">");

        // Horizontal busbar
        drawBusbar(svg, imageWidth);

        // Outgoing feeders
        for (int i = 0; i < count; i++) {

            Feeder feeder = feeders.get(i);

            int x = MARGIN + i * FEEDER_SPACING;

            drawFeeder(svg, x, feeder);
        }

        svg.append("</g>");

        svg.append("</svg>");

        return svg.toString();
    }


    // =====================================================
    // 6. IMAGE WIDTH
    // =====================================================

    private static int getImageWidth(int count) {

        return MARGIN * 2
                + (count - 1) * FEEDER_SPACING
                + 100;
    }


    // =====================================================
    // 7. DRAW HORIZONTAL BUSBAR
    // =====================================================

    private static void drawBusbar(
            StringBuilder svg,
            int imageWidth
    ) {

        appendLine(
                svg,
                MARGIN / 2,
                BUS_Y,
                imageWidth - MARGIN / 2,
                BUS_Y
        );
    }


    // =====================================================
    // 8. DRAW ONE FEEDER
    // =====================================================

    private static void drawFeeder(
            StringBuilder svg,
            int x,
            Feeder feeder
    ) {
        // Top conductor
        appendLine(svg, x, TOP_Y, x+150, TOP_Y);
        appendLine(svg, x, TOP_Y+5, x+150, TOP_Y+5);

         // Top terminal
        appendCircle(svg, x, TOP_Y, 3);

        // Top conductor
        appendLine(svg, x, TOP_Y, x, 150);



        // Breaker symbol
        drawBreakerSymbol(svg, x, 150);

        // Conductor to busbar
        appendLine(svg, x, 190, x, BUS_Y);

        // Breaker label
        drawVerticalText(
                svg,
                feeder.breaker(),
                x - 28,
                160,
                LABEL_FONT_SIZE
        );

        // Connection below busbar
        appendLine(svg, x, BUS_Y, x, BOTTOM_Y);

        // Cable label
        drawVerticalText(
                svg,
                feeder.cable(),
                x - 25,
                BOTTOM_Y - 15,
                LABEL_FONT_SIZE
        );

        // Cable length
        if (!feeder.length().isBlank()) {

            drawVerticalText(
                    svg,
                    feeder.length(),
                    x + 27,
                    BUS_Y + 145,
                    SMALL_FONT_SIZE
            );
        }

        // Cable marking
        drawCableMarking(
                svg,
                x,
                BOTTOM_Y - 20
        );
    }


    // =====================================================
    // 9. DRAW BREAKER SYMBOL
    // =====================================================

    private static void drawBreakerSymbol(
            StringBuilder svg,
            int x,
            int y
    ) {

        // Fixed contact
        appendLine(
                svg,
                x , y+40,
                x -10, y
        );


        appendLine(
                svg,
                x-12 , y+30,
                x -17, y+10
        );

        appendLine(
                svg,
                x-12 , y+30,
                x -2, y+27
        );

        appendLine(
                svg,
                x-17 , y+10,
                x -7, y+7
        );

//        // Moving contact
//        appendLine(
//                svg,
//                x - 8, y + 2,
//                x + 10, y + 36
//        );
//
//        // Lower conductor
//        appendLine(
//                svg,
//                x, y + 40,
//                x, y + 40
//        );
//
//        // Small contact mark
//        appendLine(
//                svg,
//                x + 3, y + 34,
//                x + 12, y + 30
//        );
    }


    // =====================================================
    // 10. DRAW VERTICAL TEXT
    // =====================================================

    private static void drawVerticalText(
            StringBuilder svg,
            String text,
            int x,
            int y,
            int fontSize
    ) {

        svg.append("<text ");

        svg.append("transform=\"translate(")
                .append(x)
                .append(" ")
                .append(y)
                .append(") rotate(-90)\" ");

        svg.append("x=\"0\" y=\"0\" ");

        svg.append("fill=\"#000000\" ");

        svg.append("stroke=\"none\" ");

        svg.append("font-family=\"Arial, sans-serif\" ");

        svg.append("font-size=\"")
                .append(fontSize)
                .append("\" ");

        svg.append("text-anchor=\"end\">");

        svg.append(escapeXml(text));

        svg.append("</text>");
    }


    // =====================================================
    // 11. DRAW CABLE MARKING
    // =====================================================

    private static void drawCableMarking(
            StringBuilder svg,
            int x,
            int y
    ) {

        for (int i = 0; i < 3; i++) {

            int offset = i * 6;

            appendLine(
                    svg,
                    x - 9 + offset,
                    y + 9,
                    x + 9 + offset,
                    y - 9
            );
        }
    }


    // =====================================================
    // 12. SVG LINE
    // =====================================================

    private static void appendLine(
            StringBuilder svg,
            int x1,
            int y1,
            int x2,
            int y2
    ) {

        svg.append("<line ");

        svg.append("x1=\"").append(x1).append("\" ");

        svg.append("y1=\"").append(y1).append("\" ");

        svg.append("x2=\"").append(x2).append("\" ");

        svg.append("y2=\"").append(y2).append("\"/>");
    }


    // =====================================================
    // 13. SVG CIRCLE
    // =====================================================

    private static void appendCircle(
            StringBuilder svg,
            int cx,
            int cy,
            int radius
    ) {

        svg.append("<circle ");

        svg.append("cx=\"").append(cx).append("\" ");

        svg.append("cy=\"").append(cy).append("\" ");

        svg.append("r=\"").append(radius).append("\" ");

        svg.append("fill=\"white\" ");

        svg.append("stroke=\"black\"/>");
    }


    // =====================================================
    // 14. XML ESCAPING
    // =====================================================

    private static String escapeXml(String text) {

        return text
                .replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;")
                .replace("'", "&apos;");
    }
}

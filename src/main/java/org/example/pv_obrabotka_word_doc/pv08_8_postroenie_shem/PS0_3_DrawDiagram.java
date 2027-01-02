package org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem;

import org.apache.batik.transcoder.TranscoderInput;
import org.apache.batik.transcoder.TranscoderOutput;
import org.apache.batik.transcoder.image.PNGTranscoder;
import org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSeti;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_1_PostroiteliShem.*;
import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_4_DrawFeeder.drawFeeder;

public class PS0_3_DrawDiagram {
    public static String drawDiagram(
            List<ElectroSeti.Linia> feeders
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
        svg.append("stroke-opacity=\"1\" ");
        svg.append("stroke-width=\"").append(LINE_WIDTH).append("\" ");
        svg.append("stroke-linecap=\"butt\" ");
        svg.append("stroke-linejoin=\"miter\">");
//        // Horizontal busbar
//        drawBusbar(svg, imageWidth);

        // Outgoing feeders
        for (int i = 0; i < count; i++) {

            ElectroSeti.Linia feeder = feeders.get(i);

            int x = MARGIN + i * FEEDER_SPACING;

            drawFeeder(svg, x, feeder);
        }

        svg.append("</g>");

        svg.append("</svg>");

        return svg.toString();
    }



    public static int getImageWidth(int count) {

        return MARGIN * 2
                + (count - 1) * FEEDER_SPACING
                + 100;
    }



}

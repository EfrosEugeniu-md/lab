package org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem;

public class PS0_5_DrawElements {

    public static void drawVerticalText(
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
    public static void drawHorizontalText(
            StringBuilder svg,
            String text,
            int x,
            int y,
            int fontSize
    ) {

        svg.append("<text ");

        svg.append("x=\"")
                .append(x)
                .append("\" ");

        svg.append("y=\"")
                .append(y)
                .append("\" ");

        svg.append("fill=\"#000000\" ");

        svg.append("stroke=\"none\" ");

        svg.append("font-family=\"Arial, sans-serif\" ");

        svg.append("font-size=\"")
                .append(fontSize)
                .append("\" ");

        svg.append("text-anchor=\"start\">");

        svg.append(escapeXml(text));

        svg.append("</text>");
    }
    // =====================================================
    // 11. DRAW CABLE MARKING
    // =====================================================

    public static void drawCableMarking(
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


    public static void appendLine(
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


    public static void appendCircle(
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

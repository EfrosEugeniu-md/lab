package org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem;

import org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSeti;

import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_1_PostroiteliShem.*;
import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_5_DrawElements.*;
import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_6_DrawBreakerSymbol.drawBreakerSymbol;

public class PS0_4_DrawFeeder {

    public static void drawFeeder(
            StringBuilder svg,
            int x,
            ElectroSeti.Linia feeder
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
        drawHorizontalText(
                svg,
                (feeder.avtomat().avtomatMarka() + feeder.avtomat().avtomatNominaliniiTok()),
                x - 28,
                160,
                LABEL_FONT_SIZE
        );

        // Connection below busbar
        appendLine(svg, x, BUS_Y, x, BOTTOM_Y);

        // Cable label
        drawVerticalText(
                svg,
                feeder.name(),
                x - 25,
                BOTTOM_Y - 15,
                LABEL_FONT_SIZE
        );

        // Cable length
        if (!feeder.kabeli().kabeliMarka().isBlank()) {

            drawVerticalText(
                    svg,
                    (feeder.kabeli().kabeliMarka() + feeder.kabeli().kabeliKolJilV() + feeder.kabeli().kabeliSecenie() ),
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
}

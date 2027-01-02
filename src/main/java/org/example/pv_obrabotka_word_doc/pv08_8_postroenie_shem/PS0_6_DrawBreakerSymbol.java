package org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem;

import static org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_5_DrawElements.appendLine;

public class PS0_6_DrawBreakerSymbol {

    public static void drawBreakerSymbol(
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

}

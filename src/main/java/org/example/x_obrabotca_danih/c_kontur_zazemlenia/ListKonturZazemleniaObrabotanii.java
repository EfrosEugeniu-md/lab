
package org.example.x_obrabotca_danih.c_kontur_zazemlenia;

import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

import java.util.ArrayList;
import java.util.List;

public class ListKonturZazemleniaObrabotanii {

    public static List<KonturZazemleniaObrabotanii> map(
            List<KonturZazemlenia> konturZazemlenia) {

        List<KonturZazemleniaObrabotanii> result = new ArrayList<>();

        KonturZazemleniaObrabotanii previous = createInitialObject();

        for (KonturZazemlenia element : konturZazemlenia) {

            KonturZazemleniaObrabotanii current =
                    KonturZazemleniaObrabotaniiMapper.map(element, previous);

            result.add(current);
            previous = current;
        }

        return result;
    }

    private static KonturZazemleniaObrabotanii createInitialObject() {

        KonturZazemlenia initial = new KonturZazemlenia(
                "0",
                "NisipnПесок",
                "umiditate medie",
                "sub și peste 1000 V",
                "1",
                "la tensiuni mai mare de 1000 V",
                "la tensiuni mai mare de 1000 V",
                "0",
                "0",
                "Plasă ori contur",
                "S= 400",
                "t=0.5"
        );

        return KonturZazemleniaObrabotaniiMapper.map(initial, null);
    }
}

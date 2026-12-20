
package org.example.x_obrabotca_danih.c_kontur_zazemlenia;

import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

import java.util.ArrayList;
import java.util.List;

public class List_KonturZazemleniaObrabotanii {

    public static List<KonturZazemleniaObrabotanii> map(
            List<KonturZazemlenia> konturZazemlenia) {

        List<KonturZazemleniaObrabotanii> result = new ArrayList<>();

        KonturZazemleniaObrabotanii previous = createInitialObject();

        for (KonturZazemlenia element : konturZazemlenia) {

            KonturZazemleniaObrabotanii current =
                    Mapper_KonturZazemleniaObrabotanii.map(element, previous);

            result.add(current);
            previous = current;
        }

        return result;
    }

    private static KonturZazemleniaObrabotanii createInitialObject() {

        KonturZazemlenia initial = new KonturZazemlenia(
                "0",
                "Суглинок",
                "Грунт со средней влажностью",
                "sub și peste 1000 V",
                "1",
                "la tensiuni mai mare de 1000 V",
                "la tensiuni mai mare de 1000 V",
                "0",
                "0",
                "Plasă ori contur al instalației de legare la pământ",
                "S= 400m2",
                "t=0,5m"
        );

        return Mapper_KonturZazemleniaObrabotanii.map(initial, null);
    }
}

package org.example.x_obrabotca_danih.c_kontur_zazemlenia;


import org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii.FormCode;
import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

public record KonturZazemleniaObrabotanii(

        KonturZazemlenia konturZazemlenia,
        String numberFinal,
        String tipulSoluluiFinal,
        String caracteristicaSoluluiFinal,
        String instalatiiElectriceCuTensiuneaFinal,
        String rezistivitateaSoluluiFinal,
        String destinatiaPrizeiTypeFinal,
        String destinatiaPrizeiNameObjectFinal,
        String electrodPotential,
        String electrodDeCurent,
        String Кcorectie,
        String izmerenoeSoprotivlenie,
        String ajustataSoprotivlenie,
        String normativSoprotivlenie,
        String concluzie,
        FormCode formCode
) {
}


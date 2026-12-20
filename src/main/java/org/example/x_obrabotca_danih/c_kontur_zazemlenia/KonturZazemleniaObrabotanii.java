package org.example.x_obrabotca_danih.c_kontur_zazemlenia;


import org.example.x_obrabotca_danih.c_kontur_zazemlenia.a_tipulSoluluiFinal.TipSol;
import org.example.x_obrabotca_danih.c_kontur_zazemlenia.b_caracteristicaSoluluiFinal.CoeficientUmiditate;
import org.example.x_obrabotca_danih.c_kontur_zazemlenia.e_Кcorectie.GroundCorrectionCoefficient;
import org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii.PriboriIzmeritelinie;
import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

public record KonturZazemleniaObrabotanii(

        KonturZazemlenia konturZazemlenia,
        String numberFinal,
        TipSol tipulSoluluiFinal,
        CoeficientUmiditate caracteristicaSoluluiFinal,
        String instalatiiElectriceCuTensiuneaFinal,
        String rezistivitateaSoluluiFinal,
        String destinatiaPrizeiTypeFinal,
        String destinatiaPrizeiNameObjectFinal,
        String electrodPotential,
        String electrodDeCurent,
        GroundCorrectionCoefficient Кcorectie,
        String izmerenoeSoprotivlenie,
        String ajustataSoprotivlenie,
        String normativSoprotivlenie,
        String concluzie,
        PriboriIzmeritelinie.FormCode formCode
) {
}


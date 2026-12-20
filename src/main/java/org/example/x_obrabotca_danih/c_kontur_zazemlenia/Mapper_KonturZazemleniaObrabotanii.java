package org.example.x_obrabotca_danih.c_kontur_zazemlenia;

import org.example.x_obrabotca_danih.c_kontur_zazemlenia.e_Кcorectie.GroundCorrectionCoefficient;
import org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii.PriboriIzmeritelinie;
import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

import java.util.List;

import static org.example.x_obrabotca_danih.c_kontur_zazemlenia.a_tipulSoluluiFinal.TipSol.getTipSol;
import static org.example.x_obrabotca_danih.c_kontur_zazemlenia.b_caracteristicaSoluluiFinal.CoeficientUmiditate.getCoeficientUmiditate;

public class Mapper_KonturZazemleniaObrabotanii {

    public static KonturZazemleniaObrabotanii map(
            KonturZazemlenia konturZazemlenia, KonturZazemleniaObrabotanii prediduscii) {

        return new KonturZazemleniaObrabotanii(
                konturZazemlenia,//konturZazemlenia
                konturZazemlenia.id(),//numberFinal
                getTipSol(konturZazemlenia.tipulSolului(),prediduscii),//tipulSoluluiFinal
                getCoeficientUmiditate(konturZazemlenia.caracteristicaSolului(),prediduscii),//caracteristicaSoluluiFinal
                "sub 1000 V",//instalatiiElectriceCuTensiuneaFinal
                "<100-Ω *m",//rezistivitateaSoluluiFinal
                "",//destinatiaPrizeiTypeFinal
                "Paratrăsnet ZORG Biogaz",//destinatiaPrizeiNameObjectFinal
                "50",//electrodPotential
                "70",//electrodDeCurent
                GroundCorrectionCoefficient.find(konturZazemlenia,prediduscii),//Кcorectie
                "3.7",//izmerenoeSoprotivlenie
                "13.7",//ajustataSoprotivlenie
                "30",//normativSoprotivlenie
                "3.7nnnnnnnnnnnnnn",//concluzie
                PriboriIzmeritelinie.FormCode.M416
        );

    }



    private static String getValue(
            List<String> row, int index) {

        if (index >= row.size() || row.get(index) == null) {
            return "";
        }

        return row.get(index).trim();
    }
}


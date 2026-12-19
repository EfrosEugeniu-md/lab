package org.example.x_obrabotca_danih.c_kontur_zazemlenia;

import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

import java.util.ArrayList;
import java.util.List;

public class KonturZazemleniaObrabotaniiMapper {

    public static KonturZazemleniaObrabotanii map(
            KonturZazemlenia konturZazemlenia, KonturZazemleniaObrabotanii prediduscii) {

                return     new KonturZazemleniaObrabotanii(
                            konturZazemlenia,//konturZazemlenia
                            "01",//numberFinal
                            "puțin umed",//tipulSoluluiFinal
                            "Lut (sol lutos) Суглинок",//caracteristicaSoluluiFinal
                            "sub 1000 V",//instalatiiElectriceCuTensiuneaFinal
                            "<100-Ω *m",//rezistivitateaSoluluiFinal
                            "",//destinatiaPrizeiTypeFinal
                            "Paratrăsnet ZORG Biogaz",//destinatiaPrizeiNameObjectFinal
                            "50",//electrodPotential
                            "70",//electrodDeCurent
                            "3.8",//Кcorectie
                            "3.7",//izmerenoeSoprotivlenie
                            "13.7",//ajustataSoprotivlenie
                            "30",//normativSoprotivlenie
                            "3.7nnnnnnnnnnnnnn"//concluzie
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


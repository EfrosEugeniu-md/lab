package org.example.x_obrabotca_danih.c_kontur_zazemlenia.e_Кcorectie;

import org.example.x_obrabotca_danih.c_kontur_zazemlenia.KonturZazemleniaObrabotanii;
import org.example.x_obrabotca_danih.c_kontur_zazemlenia.b_caracteristicaSoluluiFinal.CoeficientUmiditate;
import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

import static org.example.x_obrabotca_danih.c_kontur_zazemlenia.e_Кcorectie.data.*;

public enum GroundCorrectionCoefficient {

//    HORIZONTAL_STRIP_5M_08( BANDA, L_5M, T_08M, 4.3, 3.6, 2.9),
//    HORIZONTAL_STRIP_20M_08(BANDA, L_20M, T_08M, 3.6, 3.0, 2.5),
//
//    HORIZONTAL_STRIP_5M_05( BANDA, L_5M, T_05M, 8.0, 6.2, 4.4),
//    HORIZONTAL_STRIP_20M_05(BANDA, L_20M, T_05M, 6.5, 5.2, 3.8),
//
//    GRID_400M2_08(PLASA, S_400M2, T_08M, 2.6, 2.3, 2.0),
//    GRID_900M2_08(PLASA, S_900M2, T_08M, 2.2, 2.0, 1.8),
//    GRID_3600M2_08(PLASA, S_3600M2, T_08M, 1.8, 1.7, 1.6),

    GRID_400M2_05(PLASA, S_400M2, T_05M, 4.6, 3.8, 3.2),
    GRID_900M2_05(PLASA, S_900M2, T_05M, 3.6, 3.0, 2.7),
    GRID_3600M2_05(PLASA, S_3600M2, T_05M, 3.0, 2.6, 2.3),

    GRID_VERTICAL_900M2_08(PLASA_VERTICAL, S_900M2N10, T_08M, 1.6, 1.5, 1.4),
    GRID_VERTICAL_3600M2_08(PLASA_VERTICAL, S_3600M2N15, T_08M, 1.5, 1.4, 1.3),

    GRID_VERTICAL_900M2_05(PLASA_VERTICAL, S_900M2N10, T_05M, 2.1, 1.9, 1.8),
    GRID_VERTICAL_3600M2_05(PLASA_VERTICAL, S_3600M2N15, T_05M, 2.0, 1.9, 1.7),

    VERTICAL_ELECTRODE_2_5M_08(ELECTROD_VERTICAL, L_25M, T_08M, 2.00, 1.75, 1.50),
    VERTICAL_ELECTRODE_3_5M_08(ELECTROD_VERTICAL, L_35M, T_08M, 1.60, 1.40, 1.30),
    VERTICAL_ELECTRODE_5M_08(ELECTROD_VERTICAL, L_50M, T_08M, 1.30, 1.23, 1.15),

    VERTICAL_ELECTRODE_2_5M_05(ELECTROD_VERTICAL, L_25M, T_05M, 3.80, 3.00, 2.30),
    VERTICAL_ELECTRODE_3_5M_05(ELECTROD_VERTICAL, L_35M, T_05M, 2.10, 1.90, 1.60),
    VERTICAL_ELECTRODE_5M_05(ELECTROD_VERTICAL, L_50M, T_05M, 1.60, 1.45, 1.30);

    private final String type;
    private final String dimension;
    private final String depth;
    private final double k1;
    private final double k2;
    private final double k3;


    GroundCorrectionCoefficient(
            String type,
            String dimension,
            String depth,
            double k1,
            double k2,
            double k3) {
        this.type = type;
        this.dimension = dimension;
        this.depth = depth;
        this.k1 = k1;
        this.k2 = k2;
        this.k3 = k3;
    }


    public static GroundCorrectionCoefficient find(
            KonturZazemlenia konturZazemlenia, KonturZazemleniaObrabotanii prediduscii) {

        for (GroundCorrectionCoefficient coefficient : values()) {

            if (coefficient.type.equals(konturZazemlenia.tabelTipulPrizei())
                    && coefficient.dimension.equals(konturZazemlenia.tabelSize())
                    && coefficient.depth.equals(konturZazemlenia.tabelT())
            ) {

                return coefficient;
            }
        }

        return prediduscii.Кcorectie();
    }
}

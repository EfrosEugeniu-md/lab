package org.example.x_obrabotca_danih.c_kontur_zazemlenia.b_caracteristicaSoluluiFinal;

import org.example.x_obrabotca_danih.c_kontur_zazemlenia.KonturZazemleniaObrabotanii;

public enum CoeficientUmiditate {

    K1(
            "K1",
            "Влажный грунт",
            "Sol umed",
            "Измерено во влажном грунте",
            "Măsurări efectuate în sol umed",
            "На момент проведения измерений выпало большое количество осадков",
            "La momentul efectuării măsurărilor au căzut cantități mari de precipitații"
    ),

    K2(
            "K2",
            "Грунт со средней влажностью",
            "Sol cu umiditate medie",
            "Измерено в грунте со средней степенью влажности",
            "Măsurări efectuate în sol cu umiditate medie",
            "На момент проведения измерений выпало незначительное количество осадков",
            "La momentul efectuării măsurărilor au căzut cantități nesemnificative de precipitații"
    ),

    K3(
            "K3",
            "Сухой грунт",
            "Sol uscat",
            "Измерено в сухом грунте",
            "Măsurări efectuate în sol uscat",
            "Измерения проводились в сухую погоду",
            "Măsurările au fost efectuate pe timp uscat"
    );

    private final String code;
    private final String soilConditionRu;
    private final String soilConditionRo;
    private final String conditionSoilRu;
    private final String conditionSoilRo;
    private final String conditionPrecipitationRu;
    private final String conditionPrecipitationRo;

    CoeficientUmiditate(
            String code,
            String soilConditionRu,
            String soilConditionRo,
            String conditionSoilRu,
            String conditionSoilRo,
            String conditionPrecipitationRu,
            String conditionPrecipitationRo
    ) {
        this.code = code;
        this.soilConditionRu = soilConditionRu;
        this.soilConditionRo = soilConditionRo;
        this.conditionSoilRu = conditionSoilRu;
        this.conditionSoilRo = conditionSoilRo;
        this.conditionPrecipitationRu = conditionPrecipitationRu;
        this.conditionPrecipitationRo = conditionPrecipitationRo;
    }

    public String getCode() {
        return code;
    }

    public String getSoilConditionRu() {
        return soilConditionRu;
    }

    public String getSoilConditionRo() {
        return soilConditionRo;
    }

    public String getConditionSoilRu() {
        return conditionSoilRu;
    }

    public String getConditionSoilRo() {
        return conditionSoilRo;
    }

    public String getConditionPrecipitationRu() {
        return conditionPrecipitationRu;
    }

    public String getConditionPrecipitationRo() {
        return conditionPrecipitationRo;
    }

    public static CoeficientUmiditate getCoeficientUmiditate(
            String s,
            KonturZazemleniaObrabotanii prediduscii
    ) {
        if (s != null && !s.isBlank()) {
            for (CoeficientUmiditate coeficient : values()) {
                if (coeficient.getSoilConditionRu().equalsIgnoreCase(s.trim())) {
                    return coeficient;
                }
            }
        }

        return prediduscii != null
                ? prediduscii.caracteristicaSoluluiFinal()
                : null;
    }
}


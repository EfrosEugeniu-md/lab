package org.example.x_obrabotca_danih.c_kontur_zazemlenia.a_tipulSoluluiFinal;

import org.example.x_obrabotca_danih.c_kontur_zazemlenia.KonturZazemleniaObrabotanii;

public enum TipSol {

    ARGILA(
            "Глина",
            "Argilă",
            8, 70
    ),

    NISIP_FOARTE_UMED(
            "Песок сильно увлажнённый",
            "Nisip foarte umed",
            10, 60
    ),

    CERNOZIOM(
            "Чернозём",
            "Cernoziom",
            10, 50
    ),

    APA_RAULUI(
            "Речная вода",
            "Apă de râu",
            10, 80
    ),

    TURBA(
            "Торф",
            "Turbă",
            20, 20
    ),

    PAMANT_DE_GRADINA(
            "Садовая земля",
            "Pământ de grădină",
            40, 40
    ),

    SOL_LUTOS(
            "Суглинок",
            "Sol lutos",
            40, 150
    ),

    NISIP_MODERAT_UMED(
            "Песок умеренно увлажнённый",
            "Nisip moderat umed",
            60, 130
    ),

    ARGILA_PIETROASA(
            "Каменистая глина",
            "Argilă pietroasă",
            100, 100
    ),

    SOL_NISIPOS(
            "Супесок",
            "Sol nisipos",
            150, 400
    ),

    NISIP_UMED(
            "Песок влажный",
            "Nisip umed",
            130, 400
    ),

    APA_DE_CONDUCTA(
            "Водопроводная вода",
            "Apă de conductă",
            5, 60
    ),

    NISIP_USOR_UMED(
            "Песок слегка влажный",
            "Nisip ușor umed",
            400, 1500
    ),

    MARNA_CALCAR_NISIP_GROS(
            "Мергель, известняк, крупнозернистый песок",
            "Marnă, calcar, nisip grosier",
            1000, 2000
    ),

    NISIP_USCAT(
            "Песок сухой",
            "Nisip uscat",
            1500, 4200
    ),

    STANCA_BOLOVANI(
            "Скала, валуны",
            "Stâncă, bolovani",
            2000, 4000
    ),

    PIETRIS_UMED(
            "Щебень мокрый",
            "Pietriș umed",
            3000, null
    ),

    PIETRIS_USCAT(
            "Щебень сухой",
            "Pietriș uscat",
            5000, null
    ),

    SOL_MIXT(
            "Смешанный грунт (глина, известь, щебень)",
            "Sol mixt (argilă, var, pietriș)",
            80, 100
    );

    private final String nameRu;
    private final String nameRo;
    private final double resistanceMin;
    private final Integer resistanceMax;

    TipSol(String nameRu, String nameRo,
           double resistanceMin, Integer resistanceMax) {
        this.nameRu = nameRu;
        this.nameRo = nameRo;
        this.resistanceMin = resistanceMin;
        this.resistanceMax = resistanceMax;
    }

    public String getNameRu() {
        return nameRu;
    }

    public String getNameRo() {
        return nameRo;
    }

    public double getResistanceMin() {
        return resistanceMin;
    }

    public Integer getResistanceMax() {
        return resistanceMax;
    }

    public String getResistanceRange() {
        if (resistanceMax == null) {
            return "≥ " + resistanceMin;
        }

        if (resistanceMin == resistanceMax) {
            return String.valueOf(resistanceMin);
        }

        return resistanceMin + "–" + resistanceMax;
    }

    public static TipSol getTipSol(
            String s,
            KonturZazemleniaObrabotanii prediduscii
    ) {
        if (s != null && !s.isBlank()) {
            for (TipSol tipSol : TipSol.values()) {
                if (tipSol.getNameRu().equalsIgnoreCase(s.trim())) {
                    return tipSol;
                }
            }
        }

        return prediduscii != null
                ? prediduscii.tipulSoluluiFinal()
                : null;
    }

}

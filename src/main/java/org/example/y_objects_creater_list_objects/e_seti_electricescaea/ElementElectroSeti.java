package org.example.y_objects_creater_list_objects.e_seti_electricescaea;

import java.util.ArrayList;
import java.util.List;

public class ElementElectroSeti {

    private TYPE_ELEMENTOV_ELECTRO_SETI type;

    private String predidusciiElementSeti;
    private String name;
    private String aliasOrNumberOfPoints;

    private String kabeliMarka;
    private Integer kabeliKolJilV;
    private Double kabeliSecenie;
    private Integer kabeliDlina;
    private Integer kabeliSoprotivlenie;

    private String avtomatMarka;
    private String avtomatTipulDeclansatorului;
    private Double avtomatNominaliniiTok;
    private String avtomatTokSrabativaniaOrABCD;
    private Double avtomatSoprativleniaFazaNolOrIkz;
    private String avtomatTypRascepitelea;


    private List<ElementElectroSeti> children = new ArrayList<>();

    public void addChild(ElementElectroSeti child) {
        children.add(child);
    }

    // Getters and setters
    public String getPredidusciiElementSeti() {
        return predidusciiElementSeti;
    }

    public void setPredidusciiElementSeti(String predidusciiElementSeti) {
        this.predidusciiElementSeti = predidusciiElementSeti;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAliasOrNumberOfPoints() {
        return aliasOrNumberOfPoints;
    }

    public void setAliasOrNumberOfPoints(String aliasOrNumberOfPoints) {
        this.aliasOrNumberOfPoints = aliasOrNumberOfPoints;
    }

    public String getKabeliMarka() {
        return kabeliMarka;
    }

    public void setKabeliMarka(String kabeliMarka) {
        this.kabeliMarka = kabeliMarka;
    }

    public Integer getKabeliKolJilV() {
        return kabeliKolJilV;
    }

    public void setKabeliKolJilV(Integer kabeliKolJilV) {
        this.kabeliKolJilV = kabeliKolJilV;
    }

    public Double getKabeliSecenie() {
        return kabeliSecenie;
    }

    public void setKabeliSecenie(Double kabeliSecenie) {
        this.kabeliSecenie = kabeliSecenie;
    }

    public Integer getKabeliSoprotivlenie() {
        return kabeliSoprotivlenie;
    }

    public void setKabeliSoprotivlenie(Integer kabeliSoprotivlenie) {
        this.kabeliSoprotivlenie = kabeliSoprotivlenie;
    }

    public String getAvtomatMarka() {
        return avtomatMarka;
    }

    public void setAvtomatMarka(String avtomatMarka) {
        this.avtomatMarka = avtomatMarka;
    }

    public String getAvtomatTipulDeclansatorului() {
        return avtomatTipulDeclansatorului;
    }

    public void setAvtomatTipulDeclansatorului(String avtomatTipulDeclansatorului) {
        this.avtomatTipulDeclansatorului = avtomatTipulDeclansatorului;
    }

    public Double getAvtomatNominaliniiTok() {
        return avtomatNominaliniiTok;
    }

    public void setAvtomatNominaliniiTok(Double avtomatNominaliniiTok) {
        this.avtomatNominaliniiTok = avtomatNominaliniiTok;
    }

    public String getAvtomatTokSrabativaniaOrABCD() {
        return avtomatTokSrabativaniaOrABCD;
    }

    public void setAvtomatTokSrabativaniaOrABCD(String avtomatTokSrabativaniaOrABCD) {
        this.avtomatTokSrabativaniaOrABCD = avtomatTokSrabativaniaOrABCD;
    }

    public Double getAvtomatSoprativleniaFazaNolOrIkz() {
        return avtomatSoprativleniaFazaNolOrIkz;
    }

    public void setAvtomatSoprativleniaFazaNolOrIkz(Double avtomatSoprativleniaFazaNolOrIkz) {
        this.avtomatSoprativleniaFazaNolOrIkz = avtomatSoprativleniaFazaNolOrIkz;
    }

    public Integer getKabeliDlina() {
        return kabeliDlina;
    }

    public void setKabeliDlina(Integer kabeliDlina) {
        this.kabeliDlina = kabeliDlina;
    }


    public String getAvtomatTypRascepitelea() {
        return avtomatTypRascepitelea;
    }

    public void setAvtomatTypRascepitelea(String avtomatTypRascepitelea) {
        this.avtomatTypRascepitelea = avtomatTypRascepitelea;
    }

    public List<ElementElectroSeti> getChildren() {
        return children;
    }

    public void setChildren(List<ElementElectroSeti> children) {
        this.children = children;
    }

    public TYPE_ELEMENTOV_ELECTRO_SETI getType() {
        return type;
    }

    public void setType(TYPE_ELEMENTOV_ELECTRO_SETI type) {
        this.type = type;
    }

    public enum
    TYPE_ELEMENTOV_ELECTRO_SETI {
        GLAVNII_SCIT,
        SILOVOI_SCIT,
        OTHODEASCAEA_LINIA,
        GRUPOVOI_ELEMENT
    }

    public  interface NomerStolbsaVSParametrElementa {
        int PARENT = 0;
        int NAME = 1;
        int ALIAS = 2;
        int CABLE_TYPE = 3;
        int CABLE_QUANTITY_JIL = 4;
        int CABLE_SECTION = 5;
        int CABLE_RESIST = 6;
        int CABLE_LENGTH = 12;
        int PROTECTION_MARCA = 7;
        int PROTECTION_TIP_SRABATIVANIA = 8;
        int PROTECTION_TOK_NOMINALINII =            9;
        int PROTECTION_TOK_SRABATIVANIA = 10;
        int PROTECTION_R_FAZA_NULL = 11;
        int PROTECTION_TYP_RASCEPITELEA = 13;

    }
}

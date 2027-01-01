package org.example.x_obrabotca_danih.e_seti_electricescaea;

import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSeti;

import java.util.List;

import static org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSetiUtils.getPanels;
import static org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSetiUtils.getScits;

public class ElectroSeti {
    public List<ElementElectroSeti> elementElectroSetis;
    public List<Scit> scitList;


    public ElectroSeti(ElementElectroSeti nacealo){

        this.elementElectroSetis = getPanels(nacealo);
        this.scitList = getScits(nacealo);
    }

    public  record Scit(
             Linia vvod,
             List<Linia> liniaList,
             String name
    ) {

    }

    public  record Linia(
             Kabeli kabeli,
             Avtomat avtomat,
             String name
    ) {

    }

    public  record Kabeli(
             String kabeliMarka,
             Integer kabeliKolJilV,
             Double kabeliSecenie,
             Integer kabeliDlina,
             Integer kabeliSoprotivlenie
    ) {

    }

    public static record Avtomat(
             String avtomatMarka,
             String avtomatTipulDeclansatorului,
             Double avtomatNominaliniiTok,
             String avtomatTokSrabativaniaOrABCD,
             Double avtomatSoprativleniaFazaNolOrIkz,
             String avtomatTipUzoAutFu
    ) {

    }
}

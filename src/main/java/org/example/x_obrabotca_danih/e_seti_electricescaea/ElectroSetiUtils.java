package org.example.x_obrabotca_danih.e_seti_electricescaea;

import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSeti;

import java.util.*;

public class ElectroSetiUtils implements ElementElectroSeti.NomerStolbsaVSParametrElementa {
    public static List<ElectroSeti.Scit> getScits(ElementElectroSeti root) {

        List<ElectroSeti.Scit> scits = new ArrayList<>();
        List<ElementElectroSeti> panels = getPanels( root);

        for(ElementElectroSeti paneli:panels){

            ElectroSeti.Linia liniaVvod = getLinia(paneli);
            List<ElectroSeti.Linia> liniiOthodiasie = new ArrayList<>();
            for(ElementElectroSeti e:paneli.getChildren()){
                ElectroSeti.Linia x = getLinia(e);
                liniiOthodiasie.add(x);
            }

            ElectroSeti.Scit scit =new ElectroSeti.Scit(liniaVvod,liniiOthodiasie,paneli.getName());
            scits.add(scit);
        }


        return scits;
    }

    private static ElectroSeti.Linia getLinia(ElementElectroSeti paneli) {
       ElectroSeti.Kabeli kabeli= new ElectroSeti.Kabeli(
               paneli.getKabeliMarka(),
               paneli.getKabeliKolJilV(),
               paneli.getKabeliSecenie(),
               paneli.getKabeliDlina(),
               paneli.getKabeliSoprotivlenie());

       ElectroSeti.Avtomat avtomat = new ElectroSeti.Avtomat(
               paneli.getAvtomatMarka(),
               paneli.getAvtomatTipulDeclansatorului(),
               paneli.getAvtomatNominaliniiTok(),
               paneli.getAvtomatTokSrabativaniaOrABCD(),
               paneli.getAvtomatSoprativleniaFazaNolOrIkz(),
               paneli.getAvtomatTypRascepitelea()
       );
        return new ElectroSeti.Linia(kabeli,avtomat,paneli.getName());
    }

    public static ElementElectroSeti findPanel(ElementElectroSeti root, String panelName) {

        if (root == null) {
            return null;
        }

        if (root.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.SILOVOI_SCIT
                && root.getName() != null
                && root.getName().equalsIgnoreCase(panelName)) {

            return root;
        }

        for (ElementElectroSeti child : root.getChildren()) {

            ElementElectroSeti result = findPanel(child, panelName);

            if (result != null) {
                return result;
            }
        }

        return null;
    }

    public static List<ElementElectroSeti> getPanels(ElementElectroSeti root) {

        List<ElementElectroSeti> panels = new ArrayList<>();

        if (root == null) {
            return panels;
        }

        for (ElementElectroSeti child : root.getChildren()) {

            if (child.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.SILOVOI_SCIT) {
                panels.add(child);
            }

            panels.addAll(getPanels(child));
        }

        return panels;
    }

    public static List<ElementElectroSeti> getElementsWithDetailsByPanel(ElementElectroSeti root, String panelName) {

        List<ElementElectroSeti> result = new ArrayList<>();

        ElementElectroSeti panel = findPanel(root, panelName);

        if (panel == null) {
            return result;
        }

        collectElementsWithDetails(panel, result);

        return result;
    }

    private static void collectElementsWithDetails(ElementElectroSeti node, List<ElementElectroSeti> result) {

        for (ElementElectroSeti child : node.getChildren()) {

            if (child.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.OTHODEASCAEA_LINIA
                    && hasDetails(child)) {

                result.add(child);
            }

            collectElementsWithDetails(child, result);
        }
    }

    private static boolean hasDetails(ElementElectroSeti node) {

        for (ElementElectroSeti child : node.getChildren()) {

            if (child.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.GRUPOVOI_ELEMENT) {
                return true;
            }

            if (hasDetails(child)) {
                return true;
            }
        }

        return false;
    }
}

package org.example.proces_verbal.pv01;

import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSeti;

import java.util.ArrayList;
import java.util.List;

import static org.example.proces_verbal.pv01.BuilderPV01Utils.generateRandomData;
import static org.example.proces_verbal.pv01.BuilderPV01Utils.generateRandomRow;
import static org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElectricalTreeBuilderUtils.findPanel;
import static org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElectricalTreeBuilderUtils.getPanels;

public class BuilderPV01 {
    public static PV01 build(ElementElectroSeti root) {
        PV01 result = new PV01();
        int idProvod = 1;
        int idKabeli = 1;
        String curentPaneli;
        String curentPaneliAliass;
        result.pv01_1ListProvodka = new ArrayList<>();
        result.pv01_2ListKabeli = new ArrayList<>();

        List<ElementElectroSeti> panelling = getPanels(root);

        for (ElementElectroSeti paneli : panelling) {

            curentPaneli =paneli.getName();
            curentPaneliAliass="";

            ElementElectroSeti elementElectroSeti = findPanel(root,curentPaneli);

            if (elementElectroSeti == null || elementElectroSeti.getChildren() == null || elementElectroSeti.getChildren().isEmpty()) continue;

            for (ElementElectroSeti node : elementElectroSeti.getChildren()) {

                if(node != null && node.getKabeliSecenie()>16) {

                    if(curentPaneli.equals(node.getPredidusciiElementSeti())){
                        curentPaneli = node.getPredidusciiElementSeti();
                        curentPaneliAliass = node.getAliasOrNumberOfPoints();
                       PV01_2 pan = new PV01_2();
                        pan.setCircuitName(curentPaneli + "(" + curentPaneliAliass + ")");

                        result.pv01_2ListKabeli.add(pan);
                    }
                    PV01_2 kab = new PV01_2();

                    kab.setId(idKabeli++);

                    kab.setCircuitName(curentPaneliAliass +" - "+node.getName());

                    kab.setNominalVoltage("400/230");

                    kab.setCableType(node.getKabeliMarka());
                    kab.setConductorCount(node.getKabeliKolJilV());
                    kab.setCableSection(node.getKabeliSecenie());

                    kab.setTestVoltageMegoometr(2500);

                    if(node.getKabeliSoprotivlenie()==null){

                        List <List<Integer>> row = generateRandomData(50);

                        kab.setL1L2L3(row.get(0).get(kab.getId()));
                        kab.setL2L1L3(row.get(1).get(kab.getId()));
                        kab.setL3L1L2(row.get(2).get(kab.getId()));

                        if (kab.getConductorCount()>4) {
                            kab.setnL1L2L3(row.get(3).get(kab.getId()));
                        }

                        kab.setPeNL1L2L3(row.get(4).get(kab.getId()));

                    } else {
                        List<Integer> row = generateRandomRow(50);

                        kab.setL1L2L3(row.get(0));
                        kab.setL2L1L3(row.get(1));
                        kab.setL3L1L2(row.get(2));

                        if (kab.getConductorCount()>4) {
                            kab.setnL1L2L3(row.get(3));
                        }

                        kab.setPeNL1L2L3(row.get(4));
                    }

                    kab.setNormativeResistance(.5);

                    result.pv01_2ListKabeli.add(kab);

                } else {

                };

            }











//            getElementsWithDetailsByPanel(root, paneli.getName());
//
//            if (electricalNodes.isEmpty()) continue;
//
//            for (ElectricalNode node : electricalNodes) {
//
//                if (node.getChildren().isEmpty()) continue;
//                if (!node.getParentName().equals(curentPaneli)) continue;
//
//                ModelZ5 avt = new ModelZ5();
//                avt.setEquipmentName(node.getParentName() + " : " + node.getName());
//                result.add(avt);
//
//                for (ElectricalNode elm : node.getChildren()) {
//                    ModelZ5 e = new ModelZ5();
//                    e.setId(id++);
//                    e.setEquipmentName(elm.getName());
//                    e.setVerifiedElements(Integer.valueOf(elm.getAliasOrNumberOfPoints()));
//                    e.setContactType("bulon");
//                    e.setResistance(0.1);
//                    e.setNormativeResistance(0.1);
//                    result.add(e);
//                }

           // }

        }
        return result;
    }


}

package org.example.proces_verbal.z5;

import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSeti;

import java.util.ArrayList;
import java.util.List;

import static org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElectricalTreeBuilderUtils.getElementsWithDetailsByPanel;
import static org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElectricalTreeBuilderUtils.getPanels;

public class BuilderZ5 {

    public static List<ModelZ5> build(ElementElectroSeti root) {
        List<ModelZ5> result = new ArrayList<>();
        int id = 1;
        String curentPaneli;

        List<ElementElectroSeti> panelling = getPanels(root);

        for (ElementElectroSeti paneli : panelling) {

            curentPaneli =paneli.getName();
            List<ElementElectroSeti> elementElectroSetis = getElementsWithDetailsByPanel(root, paneli.getName());

            if (elementElectroSetis.isEmpty()) continue;

            for (ElementElectroSeti node : elementElectroSetis) {

                if (node.getChildren().isEmpty()) continue;
                if (!node.getPredidusciiElementSeti().equals(curentPaneli)) continue;

                ModelZ5 avt = new ModelZ5();
                avt.setEquipmentName(node.getPredidusciiElementSeti() + " : " + node.getName());
                result.add(avt);

                for (ElementElectroSeti elm : node.getChildren()) {
                    ModelZ5 e = new ModelZ5();
                    e.setId(id++);
                    e.setEquipmentName(elm.getName());
                    e.setVerifiedElements(Integer.valueOf(elm.getAliasOrNumberOfPoints()));
                    e.setContactType("bulon");
                    e.setResistance(0.1);
                    e.setNormativeResistance(0.1);
                    result.add(e);
                }

            }

        }
        return result;
    }
}












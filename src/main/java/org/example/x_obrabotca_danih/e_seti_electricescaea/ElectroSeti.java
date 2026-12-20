package org.example.x_obrabotca_danih.e_seti_electricescaea;

import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSeti;

import java.util.List;

import static org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSetiUtils.getPanels;

public class ElectroSeti {
    private List<ElementElectroSeti> economicAgentName;
    private List<Scit> economicAgentAddress;
    private String economicAgentPhone;
    private String economicAgentAdministratorName;
    private String economicAgentAdministratorPosition;

    public ElectroSeti(ElementElectroSeti nacealo){

        this.economicAgentName = getPanels(nacealo);
    }
}

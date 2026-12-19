package org.example.y_objects_creater_list_objects.a_osnovnie_danie;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class OsnovnieDanieMapper {

    public static OsnovnieDanie map(List<List<String>> rows) {

        Map<String, String> data = new HashMap<>();

        // Преобразуем Excel в Map
        for (List<String> row : rows) {

            if (row.size() < 2) {
                continue;
            }

            String key = row.get(0).trim();
            String value = row.get(1).trim();

            if (!key.isBlank()) {
                data.put(key, value);
            }
        }

        // Создаём сущность
        OsnovnieDanie report = new OsnovnieDanie();

        report.setEconomicAgentName(
                data.get("denumirea agentului economic"));

        report.setEconomicAgentAddress(
                data.get("adresa proprietarul"));

        report.setEconomicAgentPhone(
                data.get("tel proprietarul"));

        report.setEconomicAgentAdministratorName(
                data.get("numele administratorului"));

        report.setEconomicAgentAdministratorPosition(
                data.get("funcția administratorului"));

        report.setReportAdmittingPerson(
                data.get("Admitentul"));

        report.setReportAdmittingNumber(
                data.get("Nr. autorizației de lucru"));

        report.setReportObjectName(
                data.get("Obiectul"));

        report.setReportNumber(
                data.get("RAPORT TEHNIC nr."));

        report.setReportMeasurementPurpose(
                data.get("Necesitatea măsurării"));

        report.setReportApprovalDate(
                parseDate(data.get("Aprobat")));

        report.setReportMeasurementDate(
                parseDate(data.get("Data efectuarii măsurărilor")));

        report.setReportAirTemperature(
                (int) parseDouble(data.get("Temperatura aerului")));

        report.setReportAirHumidity(
                (int) parseDouble(data.get("Umiditatea aerului")));

        report.setElectricalCharacteristicsCategory(
                data.get("Categoria de alimentare"));

        report.setElectricalCharacteristicsSupplyMode(
                data.get("modul de alimentare"));

        report.setElectricalCharacteristicsSupplySystem(
                data.get("sistemul de alimentare"));

        report.setElectricalCharacteristicsHazardClass(
                data.get("Clasa de pericol"));

        report.setEquipmentType(
                data.get("tipul aparatului"));

        report.setLaboratoryName(
                data.get("denumirea laboratorului"));

        report.setLaboratoryAddress(
                data.get("adresa  telefon"));

        report.setLaboratoryNumber(
                data.get("laboratorul electrotehnic nr."));

        report.setLaboratory_Valid_Do(
                parseDate(data.get("valabilă până")));

        report.setLaboratoryDirector(
                data.get("Director"));

        report.setLaboratorySef(
                data.get("Șef de laborator"));

        report.setTeamMember1(
                data.get("membru de echipa"));

        return report;
    }

    private static LocalDate parseDate(String value) {
        return value == null || value.isBlank()
                ? null
                : LocalDate.parse(value);
    }

    private static double parseDouble(String value) {
        return value == null || value.isBlank()
                ? 0.0
                : Double.parseDouble(value);
    }
}

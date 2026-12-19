package org.example.y_objects_creater_list_objects.a_osnovnie_danie;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class OsnovnieDanie {

    // Economic agent
    private String economicAgentName;
    private String economicAgentAddress;
    private String economicAgentPhone;
    private String economicAgentAdministratorName;
    private String economicAgentAdministratorPosition;

    // Object and measurements
    private String reportAdmittingPerson;
    private String reportAdmittingNumber;
    private String reportObjectName;
    private String reportNumber;
    private String reportMeasurementPurpose;
    private LocalDate reportApprovalDate;
    private LocalDate reportMeasurementDate;
    private Integer reportAirTemperature;
    private Integer reportAirHumidity;

    // Electrical characteristics
    private String electricalCharacteristicsCategory;
    private String electricalCharacteristicsSupplyMode;
    private String electricalCharacteristicsSupplySystem;
    private String electricalCharacteristicsExplosiveClass;
    private String electricalCharacteristicsInputApparatProtection;

    // Laboratory
    private String laboratoryName;
    private String laboratoryAddress;
    private String laboratoryNumber;
    private String laboratory_Valid_S;
    private String laboratory_Valid_Do;
    private String laboratoryDirector;
    private String laboratorySef;
    private List<String> laboratoryTeamMembers = new ArrayList<>();

    public OsnovnieDanie() {
    }

    // Getters and Setters

    public String getEconomicAgentName() {
        return economicAgentName;
    }

    public void setEconomicAgentName(String economicAgentName) {
        this.economicAgentName = economicAgentName;
    }

    public String getEconomicAgentAddress() {
        return economicAgentAddress;
    }

    public void setEconomicAgentAddress(String economicAgentAddress) {
        this.economicAgentAddress = economicAgentAddress;
    }

    public String getEconomicAgentPhone() {
        return economicAgentPhone;
    }

    public void setEconomicAgentPhone(String economicAgentPhone) {
        this.economicAgentPhone = economicAgentPhone;
    }

    public String getEconomicAgentAdministratorName() {
        return economicAgentAdministratorName;
    }

    public void setEconomicAgentAdministratorName(String economicAgentAdministratorName) {
        this.economicAgentAdministratorName = economicAgentAdministratorName;
    }

    public String getEconomicAgentAdministratorPosition() {
        return economicAgentAdministratorPosition;
    }

    public void setEconomicAgentAdministratorPosition(String economicAgentAdministratorPosition) {
        this.economicAgentAdministratorPosition = economicAgentAdministratorPosition;
    }

    public String getReportAdmittingPerson() {
        return reportAdmittingPerson;
    }

    public void setReportAdmittingPerson(String reportAdmittingPerson) {
        this.reportAdmittingPerson = reportAdmittingPerson;
    }

    public String getReportAdmittingNumber() {
        return reportAdmittingNumber;
    }

    public void setReportAdmittingNumber(String reportAdmittingNumber) {
        this.reportAdmittingNumber = reportAdmittingNumber;
    }

    public String getReportObjectName() {
        return reportObjectName;
    }

    public void setReportObjectName(String reportObjectName) {
        this.reportObjectName = reportObjectName;
    }

    public String getReportNumber() {
        return reportNumber;
    }

    public void setReportNumber(String reportNumber) {
        this.reportNumber = reportNumber;
    }

    public String getReportMeasurementPurpose() {
        return reportMeasurementPurpose;
    }

    public void setReportMeasurementPurpose(String reportMeasurementPurpose) {
        this.reportMeasurementPurpose = reportMeasurementPurpose;
    }

    public LocalDate getReportApprovalDate() {
        return reportApprovalDate;
    }

    public void setReportApprovalDate(LocalDate reportApprovalDate) {
        this.reportApprovalDate = reportApprovalDate;
    }

    public LocalDate getReportMeasurementDate() {
        return reportMeasurementDate;
    }

    public void setReportMeasurementDate(LocalDate reportMeasurementDate) {
        this.reportMeasurementDate = reportMeasurementDate;
    }

    public Integer getReportAirTemperature() {
        return reportAirTemperature;
    }

    public void setReportAirTemperature(Integer reportAirTemperature) {
        this.reportAirTemperature = reportAirTemperature;
    }

    public Integer getReportAirHumidity() {
        return reportAirHumidity;
    }

    public void setReportAirHumidity(Integer reportAirHumidity) {
        this.reportAirHumidity = reportAirHumidity;
    }

    public String getElectricalCharacteristicsCategory() {
        return electricalCharacteristicsCategory;
    }

    public void setElectricalCharacteristicsCategory(String electricalCharacteristicsCategory) {
        this.electricalCharacteristicsCategory = electricalCharacteristicsCategory;
    }

    public String getElectricalCharacteristicsSupplyMode() {
        return electricalCharacteristicsSupplyMode;
    }

    public void setElectricalCharacteristicsSupplyMode(String electricalCharacteristicsSupplyMode) {
        this.electricalCharacteristicsSupplyMode = electricalCharacteristicsSupplyMode;
    }

    public String getElectricalCharacteristicsSupplySystem() {
        return electricalCharacteristicsSupplySystem;
    }

    public void setElectricalCharacteristicsSupplySystem(String electricalCharacteristicsSupplySystem) {
        this.electricalCharacteristicsSupplySystem = electricalCharacteristicsSupplySystem;
    }

    public String getElectricalCharacteristicsExplosiveClass() {
        return electricalCharacteristicsExplosiveClass;
    }

    public void setElectricalCharacteristicsExplosiveClass(String electricalCharacteristicsExplosiveClass) {
        this.electricalCharacteristicsExplosiveClass = electricalCharacteristicsExplosiveClass;
    }

    public String getElectricalCharacteristicsInputApparatProtection() {
        return electricalCharacteristicsInputApparatProtection;
    }

    public void setElectricalCharacteristicsInputApparatProtection(String electricalCharacteristicsInputApparatProtection) {
        this.electricalCharacteristicsInputApparatProtection = electricalCharacteristicsInputApparatProtection;
    }

    public String getLaboratoryName() {
        return laboratoryName;
    }

    public void setLaboratoryName(String laboratoryName) {
        this.laboratoryName = laboratoryName;
    }

    public String getLaboratoryAddress() {
        return laboratoryAddress;
    }

    public void setLaboratoryAddress(String laboratoryAddress) {
        this.laboratoryAddress = laboratoryAddress;
    }

    public String getLaboratoryNumber() {
        return laboratoryNumber;
    }

    public void setLaboratoryNumber(String laboratoryNumber) {
        this.laboratoryNumber = laboratoryNumber;
    }

    public String getLaboratory_Valid_S() {
        return laboratory_Valid_S;
    }

    public void setLaboratory_Valid_S(LocalDate laboratory_Valid_S) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ro", "RO"));
        this.laboratory_Valid_S = LocalDate.parse(laboratory_Valid_S.toString()).format(formatter);
    }

    public String getLaboratory_Valid_Do() {
        return laboratory_Valid_Do;
    }

    public void setLaboratory_Valid_Do(LocalDate laboratory_Valid_Do) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("d MMMM yyyy", new Locale("ro", "RO"));
        this.laboratory_Valid_Do = LocalDate.parse(laboratory_Valid_Do.toString()).format(formatter);
    }

    public String getLaboratoryDirector() {
        return laboratoryDirector;
    }

    public void setLaboratoryDirector(String laboratoryDirector) {
        this.laboratoryDirector = laboratoryDirector;
    }

    public String getLaboratorySef() {
        return laboratorySef;
    }

    public void setLaboratorySef(String laboratorySef) {
        this.laboratorySef = laboratorySef;
    }

    public List<String> getLaboratoryTeamMembers() {
        return laboratoryTeamMembers;
    }

    public void setLaboratoryTeamMembers(List<String> laboratoryTeamMembers) {
        this.laboratoryTeamMembers = laboratoryTeamMembers;
    }

}


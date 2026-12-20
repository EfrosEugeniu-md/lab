package org.example.x_obrabotca_danih.pv01;

public class PV01_2 {

    private int id;

    private String circuitName;

    private String nominalVoltage;


    private String cableType;
    private int conductorCount;
    private double cableSection;


    private int testVoltageMegoometr;

    private int l1L2L3;
    private int l2L1L3;
    private int l3L1L2;

    private int nL1L2L3;
    private int peNL1L2L3;


    private double normativeResistance;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCircuitName() {
        return circuitName;
    }

    public void setCircuitName(String circuitName) {
        this.circuitName = circuitName;
    }

    public String getNominalVoltage() {
        return nominalVoltage;
    }

    public void setNominalVoltage(String nominalVoltage) {
        this.nominalVoltage = nominalVoltage;
    }

    public String getCableType() {
        return cableType;
    }

    public void setCableType(String cableType) {
        this.cableType = cableType;
    }

    public int getConductorCount() {
        return conductorCount;
    }

    public void setConductorCount(int conductorCount) {
        this.conductorCount = conductorCount;
    }

    public double getCableSection() {
        return cableSection;
    }

    public void setCableSection(double cableSection) {
        this.cableSection = cableSection;
    }

    public int getTestVoltageMegoometr() {
        return testVoltageMegoometr;
    }

    public void setTestVoltageMegoometr(int testVoltageMegoometr) {
        this.testVoltageMegoometr = testVoltageMegoometr;
    }

    public int getL1L2L3() {
        return l1L2L3;
    }

    public void setL1L2L3(int l1L2L3) {
        this.l1L2L3 = l1L2L3;
    }

    public int getL2L1L3() {
        return l2L1L3;
    }

    public void setL2L1L3(int l2L1L3) {
        this.l2L1L3 = l2L1L3;
    }

    public int getL3L1L2() {
        return l3L1L2;
    }

    public void setL3L1L2(int l3L1L2) {
        this.l3L1L2 = l3L1L2;
    }

    public int getnL1L2L3() {
        return nL1L2L3;
    }

    public void setnL1L2L3(int nL1L2L3) {
        this.nL1L2L3 = nL1L2L3;
    }

    public int getPeNL1L2L3() {
        return peNL1L2L3;
    }

    public void setPeNL1L2L3(int peNL1L2L3) {
        this.peNL1L2L3 = peNL1L2L3;
    }

    public double getNormativeResistance() {
        return normativeResistance;
    }

    public void setNormativeResistance(double normativeResistance) {
        this.normativeResistance = normativeResistance;
    }
}

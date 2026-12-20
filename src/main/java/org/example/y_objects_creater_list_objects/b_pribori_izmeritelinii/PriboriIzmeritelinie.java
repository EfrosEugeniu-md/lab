package org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii;


import java.time.LocalDate;

public class PriboriIzmeritelinie {

    private FormCode formCode;                 // Denumirea aparatului
    private String type;                 // Denumirea aparatului
    private String numberOfUZina;         // Numărul de serie
    private String diapason;     // Domeniul de măsurare
    private String classP;        // Clasa de precizie
    private LocalDate verificationDate;  // Data verificării
    private LocalDate validUntil;        // Valabil până
    private String certificateNumber;    // Numărul certificatului
    private String metrologyOrganization; // Organizația emitentă

    public PriboriIzmeritelinie() {
    }

    // Getters and Setters

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getNumberOfUZina() {
        return numberOfUZina;
    }

    public void setNumberOfUZina(String numberOfUZina) {
        this.numberOfUZina = numberOfUZina;
    }

    public String getDiapason() {
        return diapason;
    }

    public void setDiapason(String diapason) {
        this.diapason = diapason;
    }

    public String getClassP() {
        return classP;
    }

    public void setClassP(String classP) {
        this.classP = classP;
    }

    public LocalDate getVerificationDate() {
        return verificationDate;
    }

    public void setVerificationDate(LocalDate verificationDate) {
        this.verificationDate = verificationDate;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDate validUntil) {
        this.validUntil = validUntil;
    }

    public String getCertificateNumber() {
        return certificateNumber;
    }

    public void setCertificateNumber(String certificateNumber) {
        this.certificateNumber = certificateNumber;
    }

    public String getMetrologyOrganization() {
        return metrologyOrganization;
    }

    public void setMetrologyOrganization(String metrologyOrganization) {
        this.metrologyOrganization = metrologyOrganization;
    }

    public void setFormCode(String formCode) {
        this.formCode = FormCode.fromString(formCode);
    }

    public enum FormCode {

        M416,
        F410,
        M405,
        M403,
        M372,
        M417;

        // Чтение: String -> Enum
        public static FormCode fromString(String value) {
            if (value == null || value.isBlank()) {
                return null;
            }

            return FormCode.valueOf(value.trim().toUpperCase());
        }

        // Запись: Enum -> String
        public String toValue() {
            return this.name();
        }
    }
}

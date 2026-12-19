package org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii;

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
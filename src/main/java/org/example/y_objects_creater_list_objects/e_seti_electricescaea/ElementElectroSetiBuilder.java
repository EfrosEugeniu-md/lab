package org.example.y_objects_creater_list_objects.e_seti_electricescaea;

import java.util.*;

public class ElementElectroSetiBuilder implements ElementElectroSeti.NomerStolbsaVSParametrElementa {

    public static ElementElectroSeti build(List<List<String>> rows) {

        // 1. Создаём ROOT
        ElementElectroSeti root = new ElementElectroSeti();
        root.setType(ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.GLAVNII_SCIT);
        root.setName("ROOT");

        // 2. Хранилища
        Map<String, ElementElectroSeti> nodes = new HashMap<>();

        // Связь строки Excel с созданным элементом
        Map<List<String>, ElementElectroSeti> rowNodes = new IdentityHashMap<>();

        nodes.put("ROOT", root);

        Set<String> parentNames = getParentNames(rows);

        extracted(rows, parentNames, nodes, rowNodes);

        // 5. Второй проход: устанавливаем связи
        ElementElectroSeti currentParent = root;
        ElementElectroSeti previousElement = null;
        ElementElectroSeti previousPaneli = null;

        for (List<String> row : rows) {

            String parentName = get(row, PARENT);
            String name = get(row, NAME);

            if (isNameNull(name)) continue;

            if (isDetail(row, name, previousElement)) continue;

            // Получаем ранее созданный элемент
            ElementElectroSeti node = rowNodes.get(row);

            // Определяем родителя
            if (parentName == null && node.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.SILOVOI_SCIT) {
                currentParent = root;
            } else {

                currentParent = nodes.get(parentName);

                if (currentParent == null && node.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.SILOVOI_SCIT) {
                    currentParent = root;
                }

                if (currentParent == null && node.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.OTHODEASCAEA_LINIA) {
                    currentParent = previousPaneli;
                }
            }

            // Присоединяем к родителю
            currentParent.addChild(node);
            node.setPredidusciiElementSeti(currentParent.getName());

            if (node.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.SILOVOI_SCIT) {
                previousElement = node;
                previousPaneli = node;
            }

            if (node.getType() == ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.OTHODEASCAEA_LINIA) {
                previousElement = node;
            }

        }

        return root;
    }

    private static boolean isNameNull(String name) {
        if (name == null) {
            return true;
        }
        return false;
    }

    private static boolean isDetail(List<String> row, String name, ElementElectroSeti previousElement) {
        // Вложенные элементы (DETAIL)
        if (name.startsWith("-")) {

            if (previousElement == null) {
                throw new IllegalStateException(
                        "No parent element for detail: " + name
                );
            }

            ElementElectroSeti detail = createNode(row);
            detail.setType(ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.GRUPOVOI_ELEMENT);

            previousElement.addChild(detail);

            return true;
        }
        return false;
    }

    private static void extracted(List<List<String>> rows, Set<String> parentNames, Map<String, ElementElectroSeti> nodes, Map<List<String>, ElementElectroSeti> rowNodes) {
        // 4. Первый проход: создаём ВСЕ обычные элементы
        for (List<String> row : rows) {

            String name = get(row, NAME);

            if (name == null || name.startsWith("-")) {
                continue;
            }

            ElementElectroSeti node = createNode(row);

            if (parentNames.contains(name)) {
                node.setType(ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.SILOVOI_SCIT);
            } else {
                node.setType(ElementElectroSeti.TYPE_ELEMENTOV_ELECTRO_SETI.OTHODEASCAEA_LINIA);
            }

            nodes.put(name, node);
            rowNodes.put(row, node);
        }
    }

    private static Set<String> getParentNames(List<List<String>> rows) {
        // 3. Определяем имена родительских элементов
        Set<String> parentNames = new HashSet<>();

        for (List<String> row : rows) {

            String parent = get(row, PARENT);
            String name = get(row, NAME);

            if (parent != null) {
                parentNames.add(parent);
                parentNames.add(name);
            }
        }
        return parentNames;
    }


    // Создание ElectricalNode из строки Excel
    private static ElementElectroSeti createNode(List<String> row) {

        ElementElectroSeti node = new ElementElectroSeti();

        node.setName(get(row, NAME));
        node.setAliasOrNumberOfPoints(get(row, ALIAS));

        node.setKabeliMarka(get(row, CABLE_TYPE));
        node.setKabeliKolJilV(getInteger(row, CABLE_QUANTITY_JIL));
        node.setKabeliSecenie(getDouble(row, CABLE_SECTION));
        node.setKabeliSoprotivlenie(getInteger(row, CABLE_RESIST));
        node.setKabeliDlina(getInteger(row, CABLE_LENGTH));

        node.setAvtomatMarka(get(row, PROTECTION_MARCA));
        node.setAvtomatTipulDeclansatorului(get(row, PROTECTION_TIP_SRABATIVANIA));
        node.setAvtomatNominaliniiTok(getDouble(row, PROTECTION_TOK_NOMINALINII));
        node.setAvtomatTokSrabativaniaOrABCD(get(row, PROTECTION_TOK_SRABATIVANIA));
        node.setAvtomatSoprativleniaFazaNolOrIkz(getDouble(row, PROTECTION_R_FAZA_NULL));
        node.setAvtomatTypRascepitelea(get(row, PROTECTION_TYP_RASCEPITELEA));


        return node;
    }

    // Получение текстового значения
    private static String get(List<String> row, int index) {

        if (row == null || index >= row.size()) {
            return null;
        }

        String value = row.get(index);

        if (value == null || value.isBlank()) {
            return null;
        }

        return value.trim();
    }

    // Получение Integer
    private static Integer getInteger(
            List<String> row,
            int index
    ) {

        String value = get(row, index);

        if (value == null) {
            return null;
        }

        return Integer.valueOf(value);
    }

    // Получение Double
    private static Double getDouble(
            List<String> row,
            int index
    ) {

        String value = get(row, index);

        if (value == null) {
            return null;
        }

        return Double.valueOf(
                value.replace(",", ".")
        );
    }
}

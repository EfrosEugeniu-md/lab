package org.example.aaa;



import org.apache.poi.xwpf.usermodel.*;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.*;

import java.math.BigInteger;

public abstract class BaseTable {

    protected static final String FONT = "Times New Roman";
    protected static final int FONT_SIZE = 9;

    protected final XWPFDocument document;

    protected BaseTable(XWPFDocument document) {
        this.document = document;
    }

    // Основной метод построения таблицы
    public abstract XWPFTable build();

    // Создание таблицы
    protected XWPFTable createTable(int rows, int columns) {
        XWPFTable table = document.createTable(rows, columns);

        setBorders(table);
        return table;
    }

    // Заполнение ячейки
    protected void setCell(
            XWPFTableCell cell,
            String value,
            boolean bold,
            int fontSize
    ) {
        cell.removeParagraph(0);

        XWPFParagraph paragraph = cell.addParagraph();
        paragraph.setAlignment(ParagraphAlignment.CENTER);
        paragraph.setVerticalAlignment(TextAlignment.CENTER);
        paragraph.setSpacingBefore(0);
        paragraph.setSpacingAfter(0);

        XWPFRun run = paragraph.createRun();
        run.setFontFamily(FONT);
        run.setFontSize(fontSize);
        run.setBold(bold);
        run.setText(value == null ? "" : value);

        cell.setVerticalAlignment(
                XWPFTableCell.XWPFVertAlign.CENTER
        );

        setCellMargins(cell, 40, 40, 40, 40);
    }

    // Настройка внутренних отступов
    protected void setCellMargins(
            XWPFTableCell cell,
            int top,
            int left,
            int bottom,
            int right
    ) {
        CTTcPr tcPr = cell.getCTTc().getTcPr();

        if (tcPr == null) {
            tcPr = cell.getCTTc().addNewTcPr();
        }

        CTTcMar margins = tcPr.isSetTcMar()
                ? tcPr.getTcMar()
                : tcPr.addNewTcMar();

        setMargin(margins, STTblWidth.DXA, top, left, bottom, right);
    }

    private void setMargin(
            CTTcMar margins,
            STTblWidth.Enum type,
            int top,
            int left,
            int bottom,
            int right
    ) {
        setMarginValue(margins, "top", type, top);
        setMarginValue(margins, "start", type, left);
        setMarginValue(margins, "bottom", type, bottom);
        setMarginValue(margins, "end", type, right);
    }

    private void setMarginValue(
            CTTcMar margins,
            String side,
            STTblWidth.Enum type,
            int value
    ) {
        CTTblWidth margin;

        switch (side) {
            case "top" -> margin = margins.isSetTop()
                    ? margins.getTop() : margins.addNewTop();
            case "start" -> margin = margins.isSetStart()
                    ? margins.getStart() : margins.addNewStart();
            case "bottom" -> margin = margins.isSetBottom()
                    ? margins.getBottom() : margins.addNewBottom();
            case "end" -> margin = margins.isSetEnd()
                    ? margins.getEnd() : margins.addNewEnd();
            default -> throw new IllegalArgumentException(side);
        }

        margin.setW(BigInteger.valueOf(value));
        margin.setType(type);
    }

    // Границы таблицы
    protected void setBorders(XWPFTable table) {
        CTTblPr properties = table.getCTTbl().getTblPr();

        CTTblBorders borders = properties.isSetTblBorders()
                ? properties.getTblBorders()
                : properties.addNewTblBorders();

        setBorder(borders.addNewTop());
        setBorder(borders.addNewBottom());
        setBorder(borders.addNewLeft());
        setBorder(borders.addNewRight());
        setBorder(borders.addNewInsideH());
        setBorder(borders.addNewInsideV());
    }

    private void setBorder(CTBorder border) {
        border.setVal(STBorder.SINGLE);
        border.setSz(BigInteger.valueOf(6));
        border.setColor("000000");
    }

    // Установка ширины столбца в пунктах
    protected void setColumnWidth(
            XWPFTable table,
            int column,
            int width
    ) {
        for (XWPFTableRow row : table.getRows()) {
            if (column < row.getTableCells().size()) {
                row.getCell(column).setWidth(width + "pt");
            }
        }
    }
}


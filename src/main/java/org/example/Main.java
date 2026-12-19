package org.example;

import org.example.z_excel_reader_list_list_strings.ExcelReader;
import org.example.y_objects_creater.baza.TechnicalReport;
import org.example.y_objects_creater.baza.TechnicalReportMapper;
import org.example.y_objects_creater.circ.Contour;
import org.example.y_objects_creater.circ.MeasurementTreeBuilder;
import org.example.y_objects_creater.shem.ElectricalNode;
import org.example.y_objects_creater.shem.ElectricalTreeBuilder;
import org.example.y_objects_creater.prib.MeasuringInstrument;
import org.example.y_objects_creater.prib.MeasuringInstrumentMapper;
import org.example.y_objects_creater.priz.GroundingMeasurement;
import org.example.y_objects_creater.priz.GroundingMeasurementMapper;
import org.example.proces_verbal.pv01.BuilderPV01;
import org.example.proces_verbal.pv01.PV01;
import org.example.proces_verbal.z5.BuilderZ5;
import org.example.proces_verbal.z5.ModelZ5;
import org.example.wordPress.ProcessVerbalForPrint;

import java.util.List;

import static org.example.z_excel_reader_list_list_strings.ExcelFileNames.getExcelFileNames;
import static org.example.z_excel_reader_list_list_strings.WordFileNames.addTimestamp;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        //z_excel_reader_list_list_strings

        String folder = "C:/temp";

        List<String> excelFiles = getExcelFileNames(folder);

        String excelFile = excelFiles.get(0);

        List<List<String>> baza = ExcelReader.read(folder + "/" + excelFile, "BAZA");
        List<List<String>> circ = ExcelReader.read(folder + "/" + excelFile, "CIRC");
        List<List<String>> shem = ExcelReader.read(folder + "/" + excelFile, "SHEM");
        List<List<String>> priz = ExcelReader.read(folder + "/" + excelFile, "PRIZ");
        List<List<String>> trasn = ExcelReader.read(folder + "/" + excelFile, "TRASN");
        List<List<String>> solul = ExcelReader.read(folder + "/" + excelFile, "SOLUL");
        List<List<String>> prib = ExcelReader.read(folder + "/" + excelFile, "PRIB");

        TechnicalReport osnovnieDanie = TechnicalReportMapper.map(baza);

        List<MeasuringInstrument> instruments =
                MeasuringInstrumentMapper.map(prib);

        List<GroundingMeasurement> measurements =
                GroundingMeasurementMapper.map(priz);
        List<Contour> contours = MeasurementTreeBuilder.build(circ);

        ElectricalNode root =
                ElectricalTreeBuilder.build(shem);

        List<ModelZ5> z5 = BuilderZ5.build(root);

        PV01 pv01 = BuilderPV01.build(root);

        ProcessVerbalForPrint.generatiaFailaWordDleaPeciati(
                osnovnieDanie,
                "C:/ELCOM-LUX/Protocols",
                addTimestamp(osnovnieDanie.getReportNumber(), excelFile)
        );
    }
}
package org.example;

import org.example.z_excelReader.ExcelReader;
import org.example.z_excelReader.model.model.baza.TechnicalReport;
import org.example.z_excelReader.model.model.baza.TechnicalReportMapper;
import org.example.z_excelReader.model.model.circ.Contour;
import org.example.z_excelReader.model.model.circ.MeasurementTreeBuilder;
import org.example.z_excelReader.model.model.shem.ElectricalNode;
import org.example.z_excelReader.model.model.shem.ElectricalTreeBuilder;
import org.example.z_excelReader.model.model.prib.MeasuringInstrument;
import org.example.z_excelReader.model.model.prib.MeasuringInstrumentMapper;
import org.example.z_excelReader.model.model.priz.GroundingMeasurement;
import org.example.z_excelReader.model.model.priz.GroundingMeasurementMapper;
import org.example.proces_verbal.pv01.BuilderPV01;
import org.example.proces_verbal.pv01.PV01;
import org.example.proces_verbal.z5.BuilderZ5;
import org.example.proces_verbal.z5.ModelZ5;
import org.example.wordPress.ProcessVerbalForPrint;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {

        List<List<String>> baza = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "BAZA");
        List<List<String>> circ = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "CIRC");
        List<List<String>> shem = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "SHEM");
        List<List<String>> priz = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "PRIZ");
        List<List<String>> trasn = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "TRASN");
        List<List<String>> solul = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "SOLUL");
        List<List<String>> prib = ExcelReader.read("C:/temp/SRL Bruder Unterweger Mol.xlsx", "PRIB");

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
                "Protocol_02_2"
        );
    }
}
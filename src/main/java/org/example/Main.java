package org.example;

import org.apache.poi.xwpf.usermodel.BreakType;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.example.w_obrabotka_word_doc.PostroiteliNijnegoKolontitula;
import org.example.w_obrabotka_word_doc.Steps;
import org.example.x_obrabotca_danih.c_kontur_zazemlenia.KonturZazemleniaObrabotanii;
import org.example.x_obrabotca_danih.c_kontur_zazemlenia.List_KonturZazemleniaObrabotanii;
import org.example.x_obrabotca_danih.e_seti_electricescaea.ElectroSeti;
import org.example.z_excel_reader_list_list_strings.ExcelReader;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanie;
import org.example.y_objects_creater_list_objects.a_osnovnie_danie.OsnovnieDanieBuilder;
import org.example.y_objects_creater_list_objects.d_seti_zazemlenia.Contour;
import org.example.y_objects_creater_list_objects.d_seti_zazemlenia.MeasurementTreeBuilder;
import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSeti;
import org.example.y_objects_creater_list_objects.e_seti_electricescaea.ElementElectroSetiBuilder;
import org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii.PriboriIzmeritelinie;
import org.example.y_objects_creater_list_objects.b_pribori_izmeritelinii.PriboriIzmeritelinieBuilder;
import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;
import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemleniaBuilder;
import org.example.x_obrabotca_danih.pv01.BuilderPV01;
import org.example.x_obrabotca_danih.pv01.PV01;
import org.example.x_obrabotca_danih.z5.BuilderZ5;
import org.example.x_obrabotca_danih.z5.ModelZ5;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;

import java.math.BigInteger;
import java.nio.file.Path;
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
        String filePath = folder + "/" + excelFile;

        List<List<String>> baza = ExcelReader.read(filePath, "BAZA");
        List<List<String>> circ = ExcelReader.read(filePath, "CIRC");
        List<List<String>> shem = ExcelReader.read(filePath, "SHEM");
        List<List<String>> priz = ExcelReader.read(filePath, "PRIZ");
        List<List<String>> trasn = ExcelReader.read(filePath, "TRASN");
        List<List<String>> solul = ExcelReader.read(filePath, "SOLUL");
        List<List<String>> prib = ExcelReader.read(filePath, "PRIB");

        // y_objects_creater_list_objects
        OsnovnieDanie osnovnieDanie = OsnovnieDanieBuilder.map(baza);
        List<PriboriIzmeritelinie> priboriIzmeritelinieList = PriboriIzmeritelinieBuilder.map(prib);
        List<KonturZazemlenia> konturZazemleniaList = KonturZazemleniaBuilder.map(priz);
        List<Contour> contours = MeasurementTreeBuilder.build(circ);
        ElementElectroSeti nacealo = ElementElectroSetiBuilder.build(shem);

        //x_obrabotca_danih
        List<KonturZazemleniaObrabotanii> mapped = List_KonturZazemleniaObrabotanii.map(konturZazemleniaList);
        ElectroSeti electroSeti = new ElectroSeti(nacealo);
        List<ModelZ5> z5 = BuilderZ5.build(nacealo);
        PV01 pv01 = BuilderPV01.build(nacealo);

        //xxxxxxxxxxxxxxx


        String outputFolder="C:/ELCOM-LUX/Protocols";
        String        fileName=addTimestamp(osnovnieDanie.getReportNumber(), excelFile);
        try (XWPFDocument doc = new XWPFDocument()) {



            Steps.nastroikaWordDokumenta(doc);

            Steps.zapolnenie_titulinoi_strsniti(doc,osnovnieDanie);

            doc.createParagraph().createRun().addBreak(BreakType.PAGE);

            Steps.zapolnenie_protokola_faza_noli(doc,osnovnieDanie);

            doc.createParagraph().createRun().addBreak(BreakType.PAGE);

            CTSectPr sectPr = doc.getDocument()
                    .getBody()
                    .getSectPr();

            sectPr.addNewPgNumType()
                    .setStart(BigInteger.ONE);
            PostroiteliNijnegoKolontitula.addFooter(
                    doc,
                    "Laboratorul electrotehnic ELCOM-LUX"
            );
            Steps.createFeeders(doc,10);
            Steps.createFeeders(doc,9);
            Steps.createFeeders(doc,8);
            Steps.createFeeders(doc,7);
            Steps.createFeeders(doc,6);

            Path output = Steps.sozdatiISohranitiFail(doc,outputFolder, fileName);

            System.out.println(
                    "Word document created: " + output.toAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
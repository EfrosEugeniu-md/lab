package org.example;

import org.apache.poi.xwpf.usermodel.*;
import org.example.pv_obrabotka_word_doc.pv00_1_litenziz_imadj_page.LitenzImagPage;
import org.example.pv_obrabotka_word_doc.pv01_1_izolatiei_echipamentelor.PV01_1_izolatiei_echipamentelor;
import org.example.pv_obrabotka_word_doc.pv01_2_izolatiei_cablurile.PV01_2_izolatiei_cablurile;
import org.example.pv_obrabotka_word_doc.pv02_1_prizei_de_pamant.PV02_1__prizei_de_pamant;
import org.example.pv_obrabotka_word_doc.pv02_2_X4.PV02_2_X4;
import org.example.pv_obrabotka_word_doc.pv02_4_impotriva_trasnetului.PV02_4_impotriva_trasnetului;
import org.example.pv_obrabotka_word_doc.pv02_5_rezist_solului.PV02_5__rezist_solului;
import org.example.pv_obrabotka_word_doc.pv03_2_conform_NAIE_6.Pv03_2_conform_NAIE_6;
import org.example.pv_obrabotka_word_doc.pv09_9_common_elements.PostroiteliDoc;
import org.example.pv_obrabotka_word_doc.pv00_0_titulnaea_stranita.TitulinaeaStranita;
import org.example.pv_obrabotka_word_doc.pv03_1_conform_NAIE_7.Pv03_1_conform_NAIE_7;
import org.example.pv_obrabotka_word_doc.pv08_8_postroenie_shem.PS0_1_PostroiteliShem;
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

        //w_obrabotka_word_doc
        String outputFolder = "C:/ELCOM-LUX/Protocols";
        String fileName = addTimestamp(osnovnieDanie.getReportNumber(), excelFile);

        try (XWPFDocument doc = new XWPFDocument()) {
            PostroiteliDoc.nastroikaWordDokumenta(doc);

            TitulinaeaStranita.zapolnenie_titulinoi_strsniti_nr_1(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            TitulinaeaStranita.zapolnenie_titulinoi_strsniti_nr_2(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            LitenzImagPage.addImage(doc);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV02_1__prizei_de_pamant.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV02_5__rezist_solului.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV02_4_impotriva_trasnetului.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV02_2_X4.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV02_5__rezist_solului.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV01_1_izolatiei_echipamentelor.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PV01_2_izolatiei_cablurile.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            Pv03_1_conform_NAIE_7.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            Pv03_2_conform_NAIE_6.zapolnenie_protokola(doc, osnovnieDanie);
            PostroiteliDoc.dobavitiRazrivStraniti(doc);

            PS0_1_PostroiteliShem.zapolnenie_shem(doc,osnovnieDanie,electroSeti);

            Path output = PostroiteliDoc.sozdatiISohranitiFail(doc, outputFolder, fileName);

            System.out.println(
                    "Word document created: " + output.toAbsolutePath());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
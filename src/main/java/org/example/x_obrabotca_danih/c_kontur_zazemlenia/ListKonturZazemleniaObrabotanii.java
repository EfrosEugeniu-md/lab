package org.example.x_obrabotca_danih.c_kontur_zazemlenia;


import org.example.y_objects_creater_list_objects.c_kontur_zazemlenia.KonturZazemlenia;

import java.util.ArrayList;
import java.util.List;

public class  ListKonturZazemleniaObrabotanii {
    public static List<KonturZazemleniaObrabotanii> map(
            List<KonturZazemlenia> konturZazemlenia) {

        List<KonturZazemleniaObrabotanii> list = new ArrayList<>();
        KonturZazemlenia m =new KonturZazemlenia("0","0","0","0","0","0","0","0","0","0","0","0");
        KonturZazemleniaObrabotanii k = KonturZazemleniaObrabotaniiMapper.map(m,null);
        for(KonturZazemlenia v : konturZazemlenia){
            KonturZazemleniaObrabotanii n=KonturZazemleniaObrabotaniiMapper.map(v,k);
            list.add(n);
            k=n;
        }

        return  list   ;

    }
}




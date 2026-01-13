package controllers;

import java.util.*;

import models.Maquina;

public class MaquinaController {
    
    // 

    public Set<Maquina> ordenarPorSubred(List<Maquina> maquinas){
        Set<Maquina> maquinasTreeSet = new TreeSet<>();
        for (Maquina maquina : maquinas) {
            maquinasTreeSet.add(maquina);
        }
        return maquinasTreeSet;
    }

}

package models;

import java.util.List;

public class Maquina implements Comparable<Maquina> {
    
    private String nombre;
    private String ip;
    private List<Integer> codigos;
    private int subred;
    private int riesgo;
    
    public Maquina(String nombre, String ip, List<Integer> codigos) {
        this.nombre = nombre;
        this.ip = ip;
        this.codigos = codigos;
        this.subred = calcularSubred();
    }

    private int calcularSubred(){
        String[] octetos = ip.split("\\.");
        String subred = octetos[2];
        return Integer.parseInt(subred);
    }

    private int calcularRiesgo(){
        return 0;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public List<Integer> getCodigos() {
        return codigos;
    }

    public void setCodigos(List<Integer> codigos) {
        this.codigos = codigos;
    }

    public int getSubred() {
        return subred;
    }

    public void setSubred(int subred) {
        this.subred = subred;
    }

    public int getRiesgo() {
        return riesgo;
    }

    public void setRiesgo(int riesgo) {
        this.riesgo = riesgo;
    }

    // Comparar por subred y luego por nombre
    @Override
    public int compareTo(Maquina o) {
        // Comparar Subred
        int comSubRed = Integer.compare(this.subred, o.subred);
        if (comSubRed != 0) {
            return comSubRed;
        }
        int comN = this.nombre.compareTo(o.getNombre());
        return comN;
    }

    
}   

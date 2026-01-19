package structures.Maps;

import java.util.*;

public class EjerciciosMapas {
    

    public Map<Integer, Integer> contarDuplicados(List<Integer> list ){
        Map<Integer, Integer> conteo = new HashMap<>();
        for (Integer num : list) {
            conteo.put(num, conteo.getOrDefault(num, 0) + 1);
        }
        return conteo;
    }

    public Integer primerElementoNoRepetido(List<Integer> list){
        Map<Integer, Integer> contador = contarDuplicados(list);
        for (Integer num : list) {
            if (contador.get(num) == 1) {
                return num;
            }
        }
        return null;
    }

    public Map<String, Integer> contarRanking(List<String[]> list){
        Map<String, Integer> ranking = new LinkedHashMap<>();

        for (String[] entrada : list) {
            String nombre = entrada[0];
            int puntaje = Integer.parseInt(entrada[1]);
            ranking.put(nombre,
                Math.max(ranking.getOrDefault(nombre, 0), puntaje)
            );
        }
        List<Map.Entry<String, Integer>> listaOrdenada =
                new ArrayList<>(ranking.entrySet());
        listaOrdenada.sort((e1, e2) ->
                e2.getValue().compareTo(e1.getValue())
        );
        Map<String, Integer> rankingOrdenado = new LinkedHashMap<>();
        for (Map.Entry<String, Integer> entry : listaOrdenada) {
            rankingOrdenado.put(entry.getKey(), entry.getValue());
        }
        return rankingOrdenado;
    }

    public static Map<String, Integer> maximoGrupo(Map<String, Integer> datos) {
        Map<String, Integer> maxPorCarrera = new HashMap<>();
        for (Map.Entry<String, Integer> entry : datos.entrySet()) {
            String clave = entry.getKey();   
            int nota = entry.getValue();
            String carrera = clave.split("-")[0];
            if (!maxPorCarrera.containsKey(carrera) ||
                nota > maxPorCarrera.get(carrera)) {

                maxPorCarrera.put(carrera, nota);
            }
        }
        return maxPorCarrera;
    }
}

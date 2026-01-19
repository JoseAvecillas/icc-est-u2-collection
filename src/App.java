import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

import controllers.MaquinaController;
import models.Maquina;
import models.Node;
import models.Person;
import structures.Maps.EjerciciosMapas;
import structures.Maps.Maps;
import structures.Sets.Sets;

public class App {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        System.out.println("Nombre: Jose Avecillas");
        //runMaps();
        //runSets();
        //runMaquina();

        runEjercicios();
    }

    private static void runEjercicios() {
        EjerciciosMapas ejercicios = new EjerciciosMapas();
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21,
            22, 23, 24, 25, 26, 27, 28, 29, 30, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 1, 2, 3, 4, 5, 6, 7, 8, 9,
            10, 18, 19, 20, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20);
        Map<Integer, Integer> resultadoEj1 = ejercicios.contarDuplicados(list);
        System.out.println(resultadoEj1);
        System.out.println("--------- EJERCICIO 2-------------");
        List<Integer> list2 = Arrays.asList(4, 5, 1, 2, 5, 4, 3, 2, 1, 6,
            7, 3, 8, 9, 6, 7, 10
        );
        int resultadoEj2 = ejercicios.primerElementoNoRepetido(list2);
        System.out.println(resultadoEj2);
        System.out.println("----------------- EJERCICIO 3 -----------------------");
        List<String[]> entradas = List.of(
        new String[]{"Ana", "80"},
        new String[]{"Luis", "90"},
        new String[]{"Carlos", "70"},
        new String[]{"Ana", "85"},
        new String[]{"Sofia", "95"},
        new String[]{"Luis", "88"},
        new String[]{"Pedro", "60"},
        new String[]{"Maria", "75"}
        );
        Map<String, Integer> resultadoEj3 = ejercicios.contarRanking(entradas);
        System.out.println(resultadoEj3);
        System.out.println("---------------------- EJERCICIO 4 ------------------");
        Map<String, Integer> datos = new HashMap<>();
        datos.put("Computacion-Ana", 85);
        datos.put("Computacion-Luis", 92);
        datos.put("Electronica-Carlos", 78);
        datos.put("Electronica-Maria", 88);
        datos.put("Computacion-Pedro", 90);
        datos.put("Mecanica-Juan", 80);
        datos.put("Mecanica-Sofia", 95);
        Map<String, Integer> resultadoEj4 = ejercicios.maximoGrupo(datos);
        System.out.println(resultadoEj4);
    }

    private static void runMaps() {
        Maps mapsClase = new Maps();
        Map<String, Integer>  hashmap = mapsClase.construirHashMap();
        System.out.println(hashmap);

        Map<String, Integer> linkedHashMap = mapsClase.construirLinkedHashMap();
        System.out.println(linkedHashMap);

        Map<String, Integer> treeMap = mapsClase.construirTreeMap();
        System.out.println(treeMap);

        Map<Person, Integer> treeMapPerson = mapsClase.construirTreeMapPersons();
        System.err.println(treeMap);
        mapsClase.printFilter(treeMapPerson);        
        
       
    }

    private static void runSets() {
        Sets setsClase = new Sets();
        Set<String> hashset = setsClase.construirHashSet();

        System.out.println(hashset);
        System.out.println(hashset.size());
        System.out.println(hashset.contains("A"));
        System.out.println("A".hashCode());
        System.out.println(Integer.hashCode(10));

        String a1 = "A";
        String a2 = "A";

        System.out.println(a1.hashCode());
        System.out.println(a2.hashCode());
        System.out.println(a1.equals(a2));

        Node<String> n1 = new Node<>("A", 20);
        Node<String> n2 = new Node<>("B", 19);

        System.out.println(n1.hashCode());
        System.out.println(n2.hashCode());
        System.out.println(n1.hashCode() == n2.hashCode());

        Set<String> linkedHashSet = setsClase.construirLinkedHashSet();
        System.out.println(linkedHashSet);

        Set<String> treeSet = setsClase.construirTreeSet();
        System.out.println(treeSet);

        Set<String> treeSetComp = setsClase.construirTreeSetComparador();
        System.out.println(treeSetComp);

        Set<Person> treePersons = setsClase.personsTreeSet();
        System.out.println(treePersons);
    }

    private static void runMaquina() {
        List<Maquina> maquinas = crearMaquinas();
        MaquinaController controller = new MaquinaController();
        Set<Maquina> maquinas2 = controller.ordenarPorSubred(maquinas);
        for (Maquina maquina : maquinas2) {
            System.out.println(maquina.getSubred() + " - " + maquina.getNombre());
        }
        System.out.println(maquinas2.size());
    }

    static List<Maquina> crearMaquinas() {
        List<Maquina> maquinas = Arrays.asList(
                new Maquina("Controlador20", "155.25.220.238", Arrays.asList(21, 30, 29, 16)),
                new Maquina("DB3", "172.144.210.32", Arrays.asList(4, 29, 16, 6, 2)),
                new Maquina("Nodo20", "107.227.99.52", Arrays.asList(13, 29, 16, 19, 21)),
                new Maquina("Web9", "152.151.220.228", Arrays.asList(6, 14, 20, 28)),
                new Maquina("Nodo1", "79.81.250.200", Arrays.asList(3, 21, 29, 2, 10)),
                new Maquina("Proxy9", "118.100.50.194", Arrays.asList(10, 21, 9)),
                new Maquina("Servidor19", "156.194.75.201", Arrays.asList(2, 12, 6, 21)),
                new Maquina("Cache13", "63.124.90.218", Arrays.asList(2, 7, 18)),
                new Maquina("Nodo18", "45.75.99.209", Arrays.asList(24, 25, 3, 19, 9)),
                new Maquina("Cache19", "170.18.150.40", Arrays.asList(10, 23, 3, 17)),
                new Maquina("Servidor5", "179.88.180.199", Arrays.asList(26, 1, 18, 10, 24)),
                new Maquina("Nodo1", "46.127.150.235", Arrays.asList(9, 8, 27, 30)),
                new Maquina("Cliente16", "61.181.150.223", Arrays.asList(23, 14, 30)),
                new Maquina("Cache5", "55.157.250.217", Arrays.asList(3, 10, 18)),
                new Maquina("Servidor6", "90.81.220.74", Arrays.asList(29, 5, 2)),
                new Maquina("Backup4", "109.136.180.44", Arrays.asList(21, 17, 7, 12, 14)),
                new Maquina("Cache11", "10.57.220.239", Arrays.asList(3, 6, 23)),
                new Maquina("Nodo7", "39.239.100.167", Arrays.asList(21, 16, 4, 15)),
                new Maquina("Controlador15", "189.71.210.192", Arrays.asList(13, 25, 6, 3)),
                new Maquina("Nodo1", "144.171.100.184", Arrays.asList(15, 20, 4, 18)),
                new Maquina("Servidor14", "157.163.120.234", Arrays.asList(20, 16, 17, 5)),
                new Maquina("Backup2", "32.60.200.93", Arrays.asList(5, 8, 26, 4, 13)),
                new Maquina("Web1", "109.145.50.136", Arrays.asList(9, 17, 1, 11, 4)),
                new Maquina("Gateway2", "162.106.99.202", Arrays.asList(3, 13, 19, 8, 14)),
                new Maquina("Controlador13", "107.96.75.65", Arrays.asList(19, 9, 16, 18, 17)),
                new Maquina("DB6", "60.161.240.214", Arrays.asList(14, 6, 26, 13, 10)),
                new Maquina("Cliente1", "125.206.50.228", Arrays.asList(18, 15, 3, 17)),
                new Maquina("Cliente20", "107.1.150.55", Arrays.asList(6, 18, 4)),
                new Maquina("Cache14", "116.240.150.64", Arrays.asList(22, 26, 4, 13)),
                new Maquina("DB20", "98.241.90.82", Arrays.asList(9, 26, 15, 25, 16)),
                new Maquina("Gateway9", "139.10.250.20", Arrays.asList(21, 30, 18)),
                new Maquina("Backup7", "131.161.150.103", Arrays.asList(29, 12, 5)),
                new Maquina("Proxy1", "146.34.200.73", Arrays.asList(10, 8, 20)),
                new Maquina("Servidor14", "16.124.50.184", Arrays.asList(6, 4, 15, 25)),
                new Maquina("Nodo19", "174.178.180.27", Arrays.asList(10, 14, 25, 30, 18)),
                new Maquina("Web17", "22.193.180.36", Arrays.asList(24, 12, 21, 6)),
                new Maquina("Web10", "93.39.210.164", Arrays.asList(15, 23, 27, 26)),
                new Maquina("Cache11", "131.127.250.68", Arrays.asList(24, 11, 1, 26, 28)),
                new Maquina("Cliente2", "138.96.75.97", Arrays.asList(15, 23, 4, 7)),
                new Maquina("Gateway13", "50.88.75.47", Arrays.asList(5, 27, 30, 2)),
                new Maquina("Proxy14", "110.209.90.236", Arrays.asList(30, 18, 7)),
                new Maquina("Servidor18", "11.15.120.159", Arrays.asList(28, 26, 4, 29, 23)),
                new Maquina("Controlador9", "175.187.220.68", Arrays.asList(13, 14, 16, 9)),
                new Maquina("Web12", "166.129.75.84", Arrays.asList(6, 10, 7)),
                new Maquina("Cache15", "133.207.50.55", Arrays.asList(2, 6, 10, 25)),
                new Maquina("Cliente3", "168.227.50.20", Arrays.asList(13, 26, 5, 14, 30)),
                new Maquina("DB4", "87.64.240.164", Arrays.asList(17, 14, 5, 23)),
                new Maquina("Nodo7", "23.248.75.5", Arrays.asList(18, 28, 10, 27, 29)),
                new Maquina("Nodo6", "169.238.150.174", Arrays.asList(6, 14, 3)),
                new Maquina("DB13", "71.248.50.86", Arrays.asList(17, 11, 12)));
        return maquinas;
    }
}

import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

// Módulo 3 - Collections e Streams

public class Main {

    public static void main(String[] args){
        // Aula 01 - List

//        List<String> alunosNaAula = List.of("Marina", "Rafael", "Bianca", "Thiago", "Rafael");
//
//        System.out.println(alunosNaAula.get(0));
//        System.out.println(alunosNaAula.size());

        // Aula 02 - Map

//        Map<String, Integer> frequenciaMensalPorAluno = new HashMap<>();
////        frequenciaMensalPorAluno.put("Marina", 22);
////        frequenciaMensalPorAluno.put("Rafael", 15);
////        frequenciaMensalPorAluno.put("Bianca", 27);
////        frequenciaMensalPorAluno.put("Thiago", 9);
////
////        int diasDaMarina = frequenciaMensalPorAluno.get("Marina");
////
////        System.out.printf("Marina foi à academia %d dias esse mês%n", diasDaMarina);

//        Map<Integer, Integer> frequenciaMensalPorMatricula = new HashMap<>();
//        frequenciaMensalPorMatricula.put(1042, 22);
//        frequenciaMensalPorMatricula.put(1078, 8);
//
//        System.out.println(frequenciaMensalPorMatricula.get(1042));

        // Aula 03 - Set

//        List<String> exerciciosDaSemana = List.of("Supino Reto", "Agachamento", "Supino Reto", "Levantamento Terra", "Agachamento", "Supino Reto");
//
//        Set<String> exerciciosUnicos = new HashSet<>(exerciciosDaSemana);
//
//        System.out.println("Total de registros: " + exerciciosDaSemana);
//        System.out.println("Exercicios unicos: " + exerciciosUnicos.size());
//
//        boolean jaTreinouLevantamentoTerra = exerciciosUnicos.contains("Levantamento Terra");
//        System.out.println(jaTreinouLevantamentoTerra);

        // Aula 04 - Streams

//        List<Double> notas = List.of(8.5, 6.0, 9.8, 7.2);
//        List<Double> notasOrdenadas = notas.stream() // inicia a stream a partir da lista notas
//                .sorted(Double::compare) // ordena os elementos do fluxo de dados (stream) usando o metódo estático compare, comparando pela ordem natural (do menor para o maior)
//                .collect(Collectors.toList()); // encerra o processamento do fluxo e reúne todos os elementos dentro de uma nova List
//        System.out.println(notasOrdenadas);

        Map<String, Integer> frequenciaMensalPorAluno = new HashMap<>();
        frequenciaMensalPorAluno.put("Marina", 22);
        frequenciaMensalPorAluno.put("Rafael", 15);
        frequenciaMensalPorAluno.put("Bianca", 27);
        frequenciaMensalPorAluno.put("Thiago", 9);
        frequenciaMensalPorAluno.put("João", 10);

        List<Map.Entry<String, Integer>> ranking = frequenciaMensalPorAluno.entrySet().stream()
                .sorted((a, b) -> Integer.compare(b.getValue(), a.getValue()))
                .toList();
//        for (Map.Entry<String, Integer> entrada : ranking){
//            System.out.printf("%s: %d dias%n", entrada.getKey(), entrada.getValue());
//        }
        List<String> podio = ranking.stream()
                .limit(3)
                .map(Map.Entry::getKey)
                .toList();

        System.out.println("Pódio do mês: " + podio);

        List<String> bateuMeta = frequenciaMensalPorAluno.entrySet().stream()
                .filter(entrada -> entrada.getValue() >= 20) // filtra por quem bate a meta
                .map(Map.Entry::getKey) // extrai a chave desse elemento, que no caso aqui é o nome da pessoa
                .toList(); // transforma numa lista
        System.out.println("Bateram a meta do mês: " + bateuMeta);

        Map<String, List<String>> alunosPorFrequencia = frequenciaMensalPorAluno.entrySet().stream() // transforma o map numa esteira de pares chave e valor
                .collect(Collectors.groupingBy( // faz um agrupamento
                   entrada -> classificarFrequencia(entrada.getValue()), /* classificador, para cada entrada que passa pela esteira,
                                                                                                 classifique a entrada pelo métodoo classificarFrequencia  */
                        Collectors.mapping(Map.Entry::getKey, Collectors.toList()) // guardar em um lista, apenas as chaves de cada entrada
                ));
        System.out.println(alunosPorFrequencia);

        // Aula 05f - Try/Catch
        Map<String, Integer> frequenciaMensalPorAluno2 = new HashMap<>();

        frequenciaMensalPorAluno2.put("Marina", 22);
        frequenciaMensalPorAluno2.put("Rafael", 15);
        frequenciaMensalPorAluno2.put("Bianca", 27);
        frequenciaMensalPorAluno2.put("Thiago", 9);

//        try {
//            int diasCarla = frequenciaMensalPorAluno.get("Carla");
//            System.out.println("Carla foi " + diasCarla + " dias esse mês");
//        } catch (NullPointerException e) {
//            System.out.println("Carla ainda não tem frequência registrada esse mês.");
//        }
        int diasCarla = frequenciaMensalPorAluno2.getOrDefault("Carla", 0);
        System.out.println("Carla foi " + diasCarla + " dias esse mês");
    }

    private static String classificarFrequencia(int dias){
        if (dias < 10) return "Esporádico";
        if (dias < 20) return "Regular";
        return "Consistente";
    }
}

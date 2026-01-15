package app;

import java.util.Map;
import java.util.TreeMap;

public class app {
    public static void main(String[] args) {
        Map<String, String> cookies = new TreeMap<>();

        // Adicionar elementos na coleção
        cookies.put("username", "Maria");
        cookies.put("email", "maria@gmail.com");
        cookies.put("telefone", "85984743975");

        // Remove a chave email
        cookies.remove("email");

        // Sobrescreve telefone
        cookies.put("telefone", "56984778414");

        // Verifica se contem a chave chamada telefone
        System.out.println("Contem telefone key: " + cookies.containsKey("telefone"));

        // Total
        System.out.println("Total: " + cookies.size());

        System.out.println("Cookies");

        // Percorrendo o conjunto de chaves
        for (String key : cookies.keySet()) {

            // Imprime a chave e o valor
            System.out.println(key + ": " + cookies.get(key));
        }
    }
}

package br.com.felipebrandao;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe para gerar todos os anagramas possíveis de uma palavra.
 *
 * @author Felipe Brandão
 */
public class Anagrama {

    /**
     * Gera todos os anagramas possíveis de uma palavra.
     *
     * @param palavra A palavra para a qual os anagramas serão gerados.
     * @return Uma lista contendo todos os anagramas possíveis da palavra.
     * @throws IllegalArgumentException Se a palavra for nula, vazia ou contiver caracteres não alfabéticos.
     */
    public static List<String> gerarAnagramas(String palavra) {

        if(palavra == null || palavra.isEmpty()) {
            throw new IllegalArgumentException("A palavra não pode ser nula ou vazia.");
        }
        if(!palavra.matches("[a-zA-Z]+")) {
            throw new IllegalArgumentException("A palavra deve conter apenas letras.");
        }

        List<String> possibilidades = new ArrayList<>();
        possiveisAnagramas("", palavra, possibilidades);
        return possibilidades;
    }

    /**
     * Método auxiliar recursivo para gerar os anagramas.
     *
     * @param prefixo O prefixo atual do anagrama.
     * @param palavra A palavra restante para formar o anagrama.
     * @param possibilidades A lista onde os anagramas serão armazenados.
     */
    private static void possiveisAnagramas(String prefixo, String palavra, List<String> possibilidades) {
        for(int i = 0; i < palavra.length(); i++) {

            String novoPrefixo = prefixo + palavra.charAt(i);
            String novaPalavra = palavra.substring(0, i) + palavra.substring(i + 1);

            if(novaPalavra.isEmpty()) {
                possibilidades.add(novoPrefixo);
            } else {
                possiveisAnagramas(novoPrefixo, novaPalavra, possibilidades);
            }
        }
    }

    public static void main(String[] args) {
        // Exemplo de uso
        List<String> anagrams = gerarAnagramas("abc");
        System.out.println("Anagramas: " + anagrams);
    }
}

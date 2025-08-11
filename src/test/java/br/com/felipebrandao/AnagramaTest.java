package br.com.felipebrandao;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AnagramaTest {

    @Test
    @DisplayName("Gerar anagramas com três letras")
    void testGerarAnagramasComTresLetras() {
        List<String> anagramas = Anagrama.gerarAnagramas("abc");
        assertEquals(6, anagramas.size(),
                "Deve haver 6 anagramas para 'abc'.");
        assertTrue(anagramas.contains("abc"),
                "O anagrama gerado deve conter 'abc'.");
        assertTrue(anagramas.contains("acb"),
                "O anagrama gerado deve conter 'acb'.");
        assertTrue(anagramas.contains("bac"),
                "O anagrama gerado deve conter 'bac'.");
        assertTrue(anagramas.contains("bca"),
                "O anagrama gerado deve conter 'bca'.");
        assertTrue(anagramas.contains("cab"),
                "O anagrama gerado deve conter 'cab'.");
        assertTrue(anagramas.contains("cba"),
                "O anagrama gerado deve conter 'cba'.");
    }

    @Test
    @DisplayName("Gerar anagramas com uma letra")
    void testGerarAnagramasComUmaLetra() {
        List<String> anagramas = Anagrama.gerarAnagramas("a");
        assertEquals(1, anagramas.size(),
                "Deve haver apenas um anagrama para uma letra.");
        assertTrue(anagramas.contains("a"),
                "O anagrama gerado deve ser a própria letra.");
    }

    @Test
    @DisplayName("Deve lancar exceção para palavra vazia")
    void testPalavraVaziaLancaExcecao() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Anagrama.gerarAnagramas("");
        });
        assertEquals("A palavra não pode ser nula ou vazia.",
                exception.getMessage(),
                "Deve lançar exceção para palavra vazia.");
    }

    @Test
    @DisplayName("Deve lancar exceção para palavra inválida")
    void testPalavraInvalidaLancaExcecao() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            Anagrama.gerarAnagramas("abc1");
        });
        assertEquals("A palavra deve conter apenas letras.",
                exception.getMessage(),
                "Deve lançar exceção para palavra inválida.");
    }
}

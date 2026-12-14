package br.senai.tcc;

import org.junit.Test;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertThrows;

import br.senai.tcc.ValidadorDados.DadosInvalidosExeception;
import br.senai.tcc.ValidadorDados.DespesaValidador;

public class DespesaValidadorTest {
    @Test
    // RF01: o app deve permitir validar e cadastrar uma despesa com dados válidos
    public void dadosValidospassa() throws DadosInvalidosExeception {
        DespesaValidador.validar("Mercado", "50.00");
    }

    // RF02: a descrição da despesa é obrigatória
    @Test
    public void descricaoEmBranco() {
        DadosInvalidosExeception e = assertThrows(
                DadosInvalidosExeception.class,
                () -> DespesaValidador.validar("   ", "50.00"));
        assertEquals("Cade a Descricao?", e.getMessage());
    }

    // RF03: o valor da despesa deve ser informado
    @Test
    public void valorNulo() {
        DadosInvalidosExeception e = assertThrows(
                DadosInvalidosExeception.class,
                () -> DespesaValidador.validar("Mercado", null));
        assertEquals("Coloca um valor valido!?", e.getMessage());
    }

    // valor só com ponto / texto não numérico
    @Test
    public void valorNaoNumerico() {
        DadosInvalidosExeception e = assertThrows(
                DadosInvalidosExeception.class,
                () -> DespesaValidador.validar("Mercado", "."));
        assertEquals("Coloca um valor valido!?", e.getMessage());
    }

    // valor menor ou igual a zero
    @Test
    public void valorMenor_IgualZero() {
        DadosInvalidosExeception e = assertThrows(
                DadosInvalidosExeception.class,
                () -> DespesaValidador.validar("Mercado", "0"));
        assertEquals("Coloca um valor valido!?", e.getMessage());
    }
}

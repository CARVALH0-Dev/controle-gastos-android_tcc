package br.senai.tcc;

import org.junit.Test;

import br.senai.tcc.ValidadorDados.DadosInvalidosExeception;
import br.senai.tcc.ValidadorDados.DespesaValidador;

public class DespesaValidadorTest {
    @Test
    // RF01: o app deve permitir validar e cadastrar uma despesa com dados válidos
    public void dadosValidospassa() throws DadosInvalidosExeception {
        DespesaValidador.validar("Mercado", "50.00");
    }
}

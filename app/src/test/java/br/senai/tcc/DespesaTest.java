package br.senai.tcc;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import org.junit.Test;

import br.senai.tcc.Modelo.Despesa;
public class DespesaTest {

    // RF04: o app deve armazenar descrição, valor e data em uma despesa
    @Test
    public void criacaoDespesa_dadosCorretos() {
        Despesa d = new Despesa(1, "Mercado", 50.0, "12/12/2026");

        assertEquals(1, d.getId());
        assertEquals("Mercado", d.getDescricao());
        assertEquals(50.0, d.getValor(), 0.001);
        assertNotNull(d.getData());
        assertTrue(d.getValor() > 0);
        assertFalse(d.getDescricao().isEmpty());
    }

}

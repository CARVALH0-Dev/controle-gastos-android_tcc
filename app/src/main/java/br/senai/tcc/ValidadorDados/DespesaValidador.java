package br.senai.tcc.ValidadorDados;

public class DespesaValidador {
    public static void validar(String descricao, String valorTexto)
        throws DadosInvalidosExeception {

        if (descricao == null || descricao.trim().isEmpty()){
                throw new DadosInvalidosExeception("Cade a Descricao?");
        }
        if (valorTexto == null) {
                throw new DadosInvalidosExeception("Coloca um valor valido!?");
        }
    }
}

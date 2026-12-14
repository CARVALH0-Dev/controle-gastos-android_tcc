package br.senai.tcc.ValidadorDados;
/**
 * Valida os dados de entrada de uma despesa antes de salvar no banco.
 */
public class DespesaValidador {

    /**
     * Confere os dados informados para uma despesa.
     *
     * @param descricao descrição da despesa, obrigatória e não pode conter apenas espaços
     * @param valorTexto valor da despesa em texto, obrigatório e numérico maior que zero
     * @throws DadosInvalidosExeception se algum dado informado for inválido
     */
    public static void validar(String descricao, String valorTexto)
        throws DadosInvalidosExeception {

        if (descricao == null || descricao.trim().isEmpty()){
                throw new DadosInvalidosExeception("Cade a Descricao?");
        }
        if (valorTexto == null || valorTexto.trim().isEmpty()) {
                throw new DadosInvalidosExeception("Coloca um valor valido!?");
        }
        try {
            double valor = Double.parseDouble(valorTexto.trim());
            if (valor <= 0) {
                throw new DadosInvalidosExeception("Coloca um valor valido!?");
            }
        } catch (NumberFormatException e) {
            throw new DadosInvalidosExeception("Coloca um valor valido!?");
        }
    }
}

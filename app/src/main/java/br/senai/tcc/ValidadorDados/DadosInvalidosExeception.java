package br.senai.tcc.ValidadorDados;

public class DadosInvalidosExeception extends Exception{
    public DadosInvalidosExeception(String mensagem){
        super(mensagem);
    }
}

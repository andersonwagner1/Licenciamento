package br.com.prefeitura.licenciamento.exception; 
@SuppressWarnings("serial")
public class ProcessoNaoEncontradoException extends Exception {
    public ProcessoNaoEncontradoException(String message) {
        super(message);
    }
}
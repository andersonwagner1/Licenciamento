package br.com.prefeitura.licenciamento.exception;

@SuppressWarnings("serial")
public class JsonProcessamentoException extends Exception {
    public JsonProcessamentoException(String message) {
        super(message);
    }

    public JsonProcessamentoException(String message, Throwable cause) {
        super(message, cause);
    }
}
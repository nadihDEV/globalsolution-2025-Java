package br.com.fiap.globalsolution.exception;

// Esta exceção será lançada quando buscarmos um recurso por ID e não o encontrarmos.
// Será tratada globalmente para retornar 404 Not Found.
public class RecursoNaoEncontradoException extends RuntimeException {

    public RecursoNaoEncontradoException(String message) {
        super(message);
    }
}
package com.example.continuum_control.exception;

public class NaoEncontradoException extends RuntimeException {
    public NaoEncontradoException(String entidade, Long id) {
        super(entidade + "com id " + id + " nao encontrado/a.");
    }
}

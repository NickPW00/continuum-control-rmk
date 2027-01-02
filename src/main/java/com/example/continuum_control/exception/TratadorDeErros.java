package com.example.continuum_control.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@RestControllerAdvice
public class TratadorDeErros extends ResponseEntityExceptionHandler {

    @ExceptionHandler(NaoEncontradoException.class)
    ProblemDetail tratarNaoEncontrado(NaoEncontradoException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(ConflitoException.class)
    ProblemDetail tratarConflito(ConflitoException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, ex.getMessage());
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    ProblemDetail tratarErrosBanco(DataIntegrityViolationException ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.CONFLICT, "Restrição violada pela requisição.");
    }

    @ExceptionHandler(AccessDeniedException.class)
    ProblemDetail tratarAcessoNaoAutorizado(Exception ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.FORBIDDEN, "Ação não autorizada.");
    }

    @ExceptionHandler(Exception.class)
    ProblemDetail erroInesperado(Exception ex){
        return ProblemDetail.forStatusAndDetail(HttpStatus.INTERNAL_SERVER_ERROR, "Erro inesperado na aplicação.");
    }
}

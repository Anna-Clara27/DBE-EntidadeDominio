package br.com.anna.gestaopessoas2026.handle;


import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import br.com.anna.gestaopessoas2026.exceptions.AcessoNaoAutorizadoException;
import br.com.anna.gestaopessoas2026.exceptions.ExceptionResponse;
import br.com.anna.gestaopessoas2026.exceptions.RequisicaoInvalidaException;

@ControllerAdvice
@RestController
public class CustomExceptionHandler extends ResponseEntityExceptionHandler{

 @ExceptionHandler(Exception.class)
    public ResponseEntity<ExceptionResponse> tratarGenerica(Exception ex, WebRequest request){
        return new ResponseEntity<>(
                new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)),
                HttpStatus.INTERNAL_SERVER_ERROR);
    }

    @ExceptionHandler(RequisicaoInvalidaException.class)
    public ResponseEntity<ExceptionResponse> tratarBad(RequisicaoInvalidaException ex, WebRequest request){
        return new ResponseEntity<>(
                new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)),
                HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(AcessoNaoAutorizadoException.class)
    public ResponseEntity<ExceptionResponse> tratarNaoAutorizado(AcessoNaoAutorizadoException ex, WebRequest request){
        return new ResponseEntity<>(
                new ExceptionResponse(new Date(), ex.getMessage(), request.getDescription(false)),
                HttpStatus.UNAUTHORIZED);
    }
}
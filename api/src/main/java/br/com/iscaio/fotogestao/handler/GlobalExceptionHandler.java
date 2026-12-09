package br.com.iscaio.fotogestao.handler;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.LinkedHashMap;
import java.util.Map;

import static org.springframework.http.HttpStatus.BAD_REQUEST;
import static org.springframework.http.HttpStatus.FORBIDDEN;
import static org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR;
import static org.springframework.http.HttpStatus.UNAUTHORIZED;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    // @Valid falhou: devolve qual campo está errado e por quê
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ErroResponse> handleValidacao(MethodArgumentNotValidException ex) {
        Map<String, String> campos = new LinkedHashMap<>();
        ex.getBindingResult().getFieldErrors()
                .forEach(erro -> campos.putIfAbsent(erro.getField(), erro.getDefaultMessage()));
        return resposta(BAD_REQUEST, "Verifique os campos informados.", campos);
    }

    // Erros de regra de negócio lançados pelos services
    // ex.: throw new ResponseStatusException(CONFLICT, "Essa data já está
    // reservada.")
    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ErroResponse> handleResponseStatus(ResponseStatusException ex) {
        HttpStatus status = HttpStatus.valueOf(ex.getStatusCode().value());
        String mensagem = ex.getReason() != null ? ex.getReason() : status.getReasonPhrase();
        return resposta(status, mensagem, null);
    }

    // Login com e-mail ou senha errados (mesma mensagem pros dois casos)
    @ExceptionHandler(BadCredentialsException.class)
    public ResponseEntity<ErroResponse> handleLoginInvalido(BadCredentialsException ex) {
        return resposta(UNAUTHORIZED, "E-mail ou senha incorretos.", null);
    }

    // Logado, mas sem permissão (ex.: @PreAuthorize num método)
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<ErroResponse> handleAcessoNegado(AccessDeniedException ex) {
        return resposta(FORBIDDEN, "Você não tem permissão para acessar este recurso.", null);
    }

    // JSON mal formado no corpo da requisição
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResponse> handleCorpoInvalido(HttpMessageNotReadableException ex) {
        return resposta(BAD_REQUEST, "Corpo da requisição inválido.", null);
    }

    // Qualquer outro erro: registra no log e devolve mensagem genérica
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResponse> handleErroInesperado(Exception ex) {
        log.error("Erro inesperado", ex);
        return resposta(INTERNAL_SERVER_ERROR, "Erro interno. Tente novamente mais tarde.", null);
    }

    private ResponseEntity<ErroResponse> resposta(HttpStatus status, String mensagem, Map<String, String> campos) {
        return ResponseEntity.status(status).body(new ErroResponse(status.value(), mensagem, campos));
    }
}
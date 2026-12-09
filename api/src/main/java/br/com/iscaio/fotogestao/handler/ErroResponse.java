package br.com.iscaio.fotogestao.handler;

import java.util.Map;

import com.fasterxml.jackson.annotation.JsonInclude;

// Formato único de erro da API ,Non Null omite qualquer valor que seja null no json.
@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErroResponse(int status, String mensagem, Map<String, String> campos) {

}
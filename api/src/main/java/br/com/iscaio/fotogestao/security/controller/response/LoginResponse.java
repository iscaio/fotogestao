package br.com.iscaio.fotogestao.security.controller.response;

public record LoginResponse(String accessToken, Long expiresIn) {
}

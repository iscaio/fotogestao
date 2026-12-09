package br.com.iscaio.fotogestao.security.controller;

import br.com.iscaio.fotogestao.security.controller.request.LoginRequest;
import br.com.iscaio.fotogestao.security.controller.response.LoginResponse;
import br.com.iscaio.fotogestao.security.service.LoginService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/login")
public class LoginController {

    @Autowired
    private LoginService loginService;

    @PostMapping
    public LoginResponse login(@Valid @RequestBody LoginRequest request) {
        return loginService.login(request);
    }
}

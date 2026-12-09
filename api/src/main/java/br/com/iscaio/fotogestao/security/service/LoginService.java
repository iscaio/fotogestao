package br.com.iscaio.fotogestao.security.service;

import br.com.iscaio.fotogestao.security.controller.request.LoginRequest;
import br.com.iscaio.fotogestao.security.controller.response.LoginResponse;
import br.com.iscaio.fotogestao.security.domain.Permissao;
import br.com.iscaio.fotogestao.security.domain.Usuario;
import br.com.iscaio.fotogestao.security.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoginService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtEncoder jwtEncoder;

    @Value("${api.jwt.expiracao-horas}")
    private long expiracaoHoras;

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail().trim().toLowerCase())
                .filter(u -> passwordEncoder.matches(request.getSenha(), u.getSenha()))
                .orElseThrow(() -> new BadCredentialsException("E-mail ou senha incorretos."));

        List<String> permissoes = usuario.getPermissoes().stream()
                .map(Permissao::getNome)
                .toList();

        long expiraEmSegundos = expiracaoHoras * 60 * 60;
        Instant agora = Instant.now();

        JwtClaimsSet jwt = JwtClaimsSet.builder()
                .issuer("fotogestao-api")
                .subject(usuario.getEmail())
                .issuedAt(agora)
                .expiresAt(agora.plusSeconds(expiraEmSegundos))
                .claim("email", usuario.getEmail())
                .claim("scope", permissoes)
                .build();

        String token = jwtEncoder.encode(JwtEncoderParameters.from(jwt)).getTokenValue();

        return new LoginResponse(token, expiraEmSegundos);
    }
}

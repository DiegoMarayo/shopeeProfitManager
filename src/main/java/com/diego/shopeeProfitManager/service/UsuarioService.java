package com.diego.shopeeProfitManager.service;

import com.diego.shopeeProfitManager.dto.CadastroUsuarioDTO;
import com.diego.shopeeProfitManager.dto.LoginResponseDTO;
import com.diego.shopeeProfitManager.dto.LoginUsuarioDTO;
import com.diego.shopeeProfitManager.dto.UsuarioResponseDTO;
import com.diego.shopeeProfitManager.exception.CredenciaisInvalidasException;
import com.diego.shopeeProfitManager.exception.EmailCadastradoException;
import com.diego.shopeeProfitManager.model.Usuario;
import com.diego.shopeeProfitManager.repository.UsuarioRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public UsuarioService(UsuarioRepository usuarioRepository,
                          BCryptPasswordEncoder passwordEncoder,
                          JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UsuarioResponseDTO cadastrarUsuario(CadastroUsuarioDTO dados) {

        if (usuarioRepository.existsByEmail(dados.getEmail())) {
            throw new EmailCadastradoException("E-mail já cadastrado.");
        }

        Usuario usuario = new Usuario();

        usuario.setNome(dados.getNome());
        usuario.setEmail(dados.getEmail());
        usuario.setSenha(passwordEncoder.encode(dados.getSenha()));

        Usuario usuarioSalvo = usuarioRepository.save(usuario);

        return new UsuarioResponseDTO(
                usuarioSalvo.getId(),
                usuarioSalvo.getNome(),
                usuarioSalvo.getEmail(),
                usuarioSalvo.getAtivo(),
                usuarioSalvo.getDataCadastro()
        );
    }

    public LoginResponseDTO autenticarUsuario(LoginUsuarioDTO dados) {

        Usuario usuario = usuarioRepository.findByEmail(dados.getEmail())
                .orElseThrow(() -> new CredenciaisInvalidasException("E-mail ou senha inválidos."));

        if (!usuario.getAtivo()) {
            throw new CredenciaisInvalidasException("E-mail ou senha inválidos.");
        }

        if(!passwordEncoder.matches(dados.getSenha(), usuario.getSenha())) {
            throw new CredenciaisInvalidasException("E-mail ou senha inválidos.");
        }

        String token = jwtService.gerarToken(usuario.getEmail());

        UsuarioResponseDTO usuarioResponse = new UsuarioResponseDTO(
                usuario.getId(),
                usuario.getNome(),
                usuario.getEmail(),
                usuario.getAtivo(),
                usuario.getDataCadastro()
        );

        return new LoginResponseDTO(
                token,
                "Bearer",
                86400000L,
                usuarioResponse
        );
    }

}

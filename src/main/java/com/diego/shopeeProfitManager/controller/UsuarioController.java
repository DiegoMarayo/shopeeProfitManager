package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.CadastroUsuarioDTO;
import com.diego.shopeeProfitManager.dto.LoginResponseDTO;
import com.diego.shopeeProfitManager.dto.LoginUsuarioDTO;
import com.diego.shopeeProfitManager.dto.UsuarioResponseDTO;
import com.diego.shopeeProfitManager.service.UsuarioService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastro")
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(
            @Valid @RequestBody CadastroUsuarioDTO dados) {

        UsuarioResponseDTO usuario = usuarioService.cadastrarUsuario(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> autenticarUsuario(
            @Valid @RequestBody LoginUsuarioDTO dados) {

        LoginResponseDTO usuario = usuarioService.autenticarUsuario(dados);

        return ResponseEntity.ok(usuario);
    }
}

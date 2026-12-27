package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.CadastroUsuarioDTO;
import com.diego.shopeeProfitManager.dto.LoginResponseDTO;
import com.diego.shopeeProfitManager.dto.LoginUsuarioDTO;
import com.diego.shopeeProfitManager.dto.UsuarioResponseDTO;
import com.diego.shopeeProfitManager.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/usuarios")
@Tag(
        name = "Users",
        description = "User registration and authentication"
)
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @PostMapping("/cadastro")
    @SecurityRequirements
    @Operation(
            summary = "Register a new user",
            description = "Creates a new user account"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "User registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid registration data")
    })
    public ResponseEntity<UsuarioResponseDTO> cadastrarUsuario(
            @Valid @RequestBody CadastroUsuarioDTO dados) {

        UsuarioResponseDTO usuario = usuarioService.cadastrarUsuario(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }

    @PostMapping("/login")
    @SecurityRequirements
    @Operation(
            summary = "Authenticate user",
            description = "Authenticates a user and returns a JWT token"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Authentication successful"),
            @ApiResponse(responseCode = "400", description = "Invalid credentials")
    })
    public ResponseEntity<LoginResponseDTO> autenticarUsuario(
            @Valid @RequestBody LoginUsuarioDTO dados) {

        LoginResponseDTO usuario = usuarioService.autenticarUsuario(dados);

        return ResponseEntity.ok(usuario);
    }
}

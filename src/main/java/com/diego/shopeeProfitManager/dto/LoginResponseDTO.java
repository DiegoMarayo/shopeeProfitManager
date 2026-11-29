package com.diego.shopeeProfitManager.dto;

public class LoginResponseDTO {

    private String token;
    private String tipo;
    private Long expiresIn;
    private UsuarioResponseDTO usuario;

    public LoginResponseDTO() {}

    public LoginResponseDTO(
            String token,
            String tipo,
            Long expiresIn,
            UsuarioResponseDTO usuario) {

        this.token = token;
        this.tipo = tipo;
        this.expiresIn = expiresIn;
        this.usuario = usuario;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Long getExpiresIn() {
        return expiresIn;
    }

    public void setExpiresIn(Long expiresIn) {
        this.expiresIn = expiresIn;
    }

    public UsuarioResponseDTO getUsuario() {
        return usuario;
    }

    public void setUsuario(UsuarioResponseDTO usuario) {
        this.usuario = usuario;
    }
}

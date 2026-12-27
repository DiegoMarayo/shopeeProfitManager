package com.diego.shopeeProfitManager.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class ProdutoRequestDTO {

    @Schema(
            description = "Product ID in the Shopee marketplace",
            example = "58252771081",
            requiredMode = Schema.RequiredMode.NOT_REQUIRED
    )
    @Positive(message = "O ID do produto no marketplace deve ser positivo.")
    private Long idProdutoMarketplace;

    @Schema(
            description = "Product name",
            example = "Kit 3 Pairs of Cycling Socks",
            requiredMode = Schema.RequiredMode.REQUIRED,
            maxLength = 500
    )
    @NotBlank(message = "O nome do produto é obrigatório.")
    @Size(max = 500, message = "O nome do produto deve ter no máximo 500 caracteres.")
    private String nomeProduto;

    public Long getIdProdutoMarketplace() {
        return idProdutoMarketplace;
    }

    public void setIdProdutoMarketplace(Long idProdutoMarketplace) {
        this.idProdutoMarketplace = idProdutoMarketplace;
    }

    public String getNomeProduto() {
        return nomeProduto;
    }

    public void setNomeProduto(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }
}

package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.ConfiguracaoImpostoRequestDTO;
import com.diego.shopeeProfitManager.model.ConfiguracaoImposto;
import com.diego.shopeeProfitManager.service.ConfiguracaoImpostoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/configuracoes/impostos")
@Validated
@Tag(
        name = "Tax Settings",
        description = "Tax configuration management"
)
public class ConfiguracaoImpostoController {

    private final ConfiguracaoImpostoService configuracaoImpostoService;

    public ConfiguracaoImpostoController(ConfiguracaoImpostoService configuracaoImpostoService) {
        this.configuracaoImpostoService = configuracaoImpostoService;
    }

    @PostMapping("/{mes}/{ano}")
    @Operation(
            summary = "Register or update tax settings",
            description = "Saves or updates tax settings for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tax settings saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid tax configuration data")
    })
    public ConfiguracaoImposto cadastrarOuAtualizar(
            @PathVariable  Integer mes,
            @PathVariable  Integer ano,
            @RequestBody @Valid ConfiguracaoImpostoRequestDTO dto) {

        return configuracaoImpostoService.cadastrarOuAtualizar(mes, ano, dto);

    }

    @GetMapping("/{mes}/{ano}")
    @Operation(
            summary = "Get tax settings",
            description = "Retrieves tax settings for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tax settings retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Tax settings not found")
    })
    public ConfiguracaoImposto buscarPorPeriodo(
            @PathVariable  Integer mes,
            @PathVariable  Integer ano) {

        return configuracaoImpostoService.buscarPorPeriodo(mes, ano);

    }

    @GetMapping
    @Operation(
            summary = "Get tax settings history",
            description = "Returns the history of tax configurations"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Tax settings history retrieved successfully")
    })
    public List<ConfiguracaoImposto> buscarHistorico() {

        return configuracaoImpostoService.buscarHistorico();
    }

}

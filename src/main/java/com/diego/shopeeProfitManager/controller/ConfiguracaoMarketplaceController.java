package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.ConfiguracaoMarketplaceRequestDTO;
import com.diego.shopeeProfitManager.model.ConfiguracaoMarketplace;
import com.diego.shopeeProfitManager.service.ConfiguracaoMarketplaceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/configuracoes/marketplaces")
@Tag(
        name = "Marketplace Settings",
        description = "Marketplace configuration management"
)
public class ConfiguracaoMarketplaceController {

    private final ConfiguracaoMarketplaceService configuracaoMarketplaceService;

    public ConfiguracaoMarketplaceController(ConfiguracaoMarketplaceService configuracaoMarketplaceService) {
        this.configuracaoMarketplaceService = configuracaoMarketplaceService;
    }

    @PostMapping("/{mes}/{ano}")
    @Operation(
            summary = "Register or update marketplace settings",
            description = "Saves or updates marketplace settings for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Settings saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid configuration data")
    })
    public ConfiguracaoMarketplace cadastrarOuAtualizar(
            @PathVariable Integer mes,
            @PathVariable Integer ano,
            @RequestBody @Valid ConfiguracaoMarketplaceRequestDTO dto) {

        return configuracaoMarketplaceService.cadastrarOuAtualizar(mes, ano, dto);

    }

    @GetMapping("/{mes}/{ano}")
    @Operation(
            summary = "Get marketplace settings",
            description = "Retrieves marketplace settings for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Settings retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Settings not found")
    })
    public ConfiguracaoMarketplace buscarConfiguracao(
            @PathVariable Integer mes,
            @PathVariable Integer ano
    ) {
        return configuracaoMarketplaceService.buscarPorPeriodo(mes, ano);
    }

    @GetMapping
    @Operation(
            summary = "Get marketplace settings history",
            description = "Returns the history of marketplace configurations"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Settings history retrieved successfully")
    })
    public List<ConfiguracaoMarketplace> buscarHistorico() {
        return configuracaoMarketplaceService.buscarHistorico();
    }

}

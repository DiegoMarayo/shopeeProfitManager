package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.DespesaAdsMensalRequestDTO;
import com.diego.shopeeProfitManager.model.DespesaAdsMensal;
import com.diego.shopeeProfitManager.service.DespesaAdsMensalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/configuracoes/ads")
@Tag(
        name = "Advertising Costs",
        description = "Monthly advertising expense management"
)
public class DespesaAdsMensalController {

    private final DespesaAdsMensalService despesaAdsMensalService;

    public DespesaAdsMensalController(DespesaAdsMensalService despesaAdsMensalService) {
        this.despesaAdsMensalService = despesaAdsMensalService;
    }

    @PostMapping("/{mes}/{ano}")
    @Operation(
            summary = "Register or update advertising costs",
            description = "Saves or updates advertising expenses for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Advertising costs saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid advertising cost data")
    })
    public DespesaAdsMensal cadastrarOuAtualizar(
            @PathVariable Integer mes,
            @PathVariable Integer ano,
            @RequestBody @Valid DespesaAdsMensalRequestDTO dto) {

        return despesaAdsMensalService.cadastrarOuAtualizar(mes, ano, dto);

    }

    @GetMapping("/{mes}/{ano}")
    @Operation(
            summary = "Get advertising costs",
            description = "Retrieves advertising expenses for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Advertising costs retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Advertising costs not found")
    })
    public DespesaAdsMensal buscarPorPeriodo(
            @PathVariable Integer mes,
            @PathVariable Integer ano) {

        return despesaAdsMensalService.buscarPorPeriodo(mes, ano);
    }

    @GetMapping("/historico")
    @Operation(
            summary = "Get advertising costs history",
            description = "Returns the history of monthly advertising expenses"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Advertising costs history retrieved successfully")
    })
    public List<DespesaAdsMensal> buscarHistorico() {

        return despesaAdsMensalService.buscarHistorico();
    }
}

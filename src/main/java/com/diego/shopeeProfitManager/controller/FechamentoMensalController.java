package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.model.FechamentoMensal;
import com.diego.shopeeProfitManager.service.FechamentoMensalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/fechamentos")
@Tag(
        name = "Monthly Closings",
        description = "Monthly financial closing and reports"
)
public class FechamentoMensalController {

    private final FechamentoMensalService fechamentoMensalService;

    public FechamentoMensalController(FechamentoMensalService fechamentoMensalService) {
        this.fechamentoMensalService = fechamentoMensalService;
    }

    @PostMapping("/{mes}/{ano}")
    @Operation(
            summary = "Generate monthly closing",
            description = "Calculates and generates the financial closing for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Monthly closing generated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid month or year")
    })
    public FechamentoMensal gerarFechamentoMensal(@PathVariable Integer mes, @PathVariable Integer ano) {

        return fechamentoMensalService.gerarFechamentoMensal(mes, ano);
    }

    @GetMapping("/{mes}/{ano}")
    @Operation(
            summary = "Get monthly closing",
            description = "Retrieves the financial closing for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Monthly closing retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Monthly closing not found")
    })
    public FechamentoMensal buscarFechamentoPorPeriodo(@PathVariable Integer mes, @PathVariable Integer ano) {

        return fechamentoMensalService.buscarFechamentoPorPeriodo(mes, ano);
    }

    @GetMapping
    @Operation(
            summary = "Get closing history",
            description = "Returns the history of all monthly financial closings"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Closing history retrieved successfully")
    })
    public List<FechamentoMensal> buscarHistoricoFechamentos() {

        return fechamentoMensalService.buscarHistoricoFechamentos();
    }

}

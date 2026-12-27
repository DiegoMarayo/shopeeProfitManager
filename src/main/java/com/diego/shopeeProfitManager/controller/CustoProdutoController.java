package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.CustoProdutoImportacaoDTO;
import com.diego.shopeeProfitManager.dto.CustoProdutoRequestDTO;
import com.diego.shopeeProfitManager.service.CustoProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import com.diego.shopeeProfitManager.model.CustoProduto;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
@Validated
@Tag(
        name = "Costs",
        description = "Product cost management and calculations"
)
public class CustoProdutoController {

    private final CustoProdutoService custoProdutoService;

    public CustoProdutoController(CustoProdutoService custoProdutoService) {
        this.custoProdutoService = custoProdutoService;
    }

    @PostMapping("/produtos/{produtoId}/custos/{mes}/{ano}")
    @Operation(
            summary = "Register or update product cost",
            description = "Registers or updates the cost of a product for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product cost saved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid request data"),
            @ApiResponse(responseCode = "404", description = "Product not found")
    })
    public CustoProduto cadastrarCusto(
            @PathVariable @Positive(message = "O ID do produto deve ser positivo") Long produtoId,
            @PathVariable @Min(value = 1, message = "O mês deve ser entre 1 e 12.")
                @Max(value = 12, message = "O mês deve ser entre 1 e 12.") Integer mes,
            @PathVariable @Positive(message = "O ano deve ser positivo") Integer ano,
            @RequestBody @Valid CustoProdutoRequestDTO dto) {

        return custoProdutoService.cadastrarOuAtualizarCusto(produtoId, mes, ano, dto);
    }

    @GetMapping("/produtos/{produtoId}/custos/{mes}/{ano}")
    @Operation(
            summary = "Get product cost",
            description = "Retrieves the cost of a product for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product cost retrieved successfully"),
            @ApiResponse(responseCode = "404", description = "Product cost not found")
    })
    public CustoProduto buscarCusto(
            @PathVariable @Positive(message = "O ID do produto deve ser positivo") Long produtoId,
            @PathVariable @Min(value = 1, message = "O mês deve ser entre 1 e 12.")
            @Max(value = 12, message = "O mês deve ser entre 1 e 12.") Integer mes,
            @PathVariable @Positive(message = "O ano deve ser positivo") Integer ano ) {

        return custoProdutoService.buscarCustoPorProdutoEPeriodo(produtoId, mes, ano);
    }

    @GetMapping("/produtos/{produtoId}/custos/{mes}/{ano}/unitario")
    @Operation(
            summary = "Calculate unit cost",
            description = "Calculates the total unit cost, including product cost, packaging and additional expenses"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Unit cost calculated successfully"),
            @ApiResponse(responseCode = "404", description = "Product cost not found")
    })
    public BigDecimal calcularCustoUnitario(
            @PathVariable @Positive(message = "O ID do produto deve ser positivo") Long produtoId,
            @PathVariable @Min(value = 1, message = "O mês deve ser entre 1 e 12.")
            @Max(value = 12, message = "O mês deve ser entre 1 e 12.") Integer mes,
            @PathVariable @Positive(message = "O ano deve ser positivo") Integer ano) {

        return custoProdutoService.calcularCustoTotalUnitario(produtoId, mes, ano);
    }

    @PostMapping("/importacoes/custos/{mes}/{ano}")
    @Operation(
            summary = "Import product costs in bulk",
            description = "Imports or updates costs for multiple products in a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product costs imported successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid import data"),
            @ApiResponse(responseCode = "404", description = "One or more products not found")
    })
    public List<CustoProduto> importarCustoEmLote(
            @PathVariable @Min(value = 1, message = "O mês deve ser entre 1 e 12.")
            @Max(value = 12, message = "O mês deve ser entre 1 e 12.") Integer mes,
            @PathVariable @Positive(message = "O ano deve ser positivo") Integer ano,
            @RequestBody List<@Valid CustoProdutoImportacaoDTO> custos) {

        return custoProdutoService.importarCustosEmLote(custos, mes, ano);
    }

    @GetMapping("/produtos/{produtoId}/custos/{mes}/{ano}/mensal")
    @Operation(
            summary = "Calculate monthly product cost",
            description = "Calculates the total monthly cost based on unit cost and quantity sold"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Monthly cost calculated successfully"),
            @ApiResponse(responseCode = "404", description = "Cost or monthly sales data not found")
    })
    public BigDecimal calcularCustoTotalMensal(
            @PathVariable @Positive(message = "O ID do produto deve ser positivo") Long produtoId,
            @PathVariable @Min(value = 1, message = "O mês deve ser entre 1 e 12.")
            @Max(value = 12, message = "O mês deve ser entre 1 e 12.") Integer mes,
            @PathVariable @Positive(message = "O ano deve ser positivo") Integer ano) {

        return custoProdutoService.calcularCustoTotalMensal(produtoId, mes, ano);
    }

}

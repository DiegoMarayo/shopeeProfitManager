package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.DespesaOperacionalRequestDTO;
import com.diego.shopeeProfitManager.model.DespesaOperacional;
import com.diego.shopeeProfitManager.service.DespesaOperacionalService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/despesas/operacionais")
@Tag(
        name = "Operational Expenses",
        description = "Management of monthly operational expenses"
)
public class DespesaOperacionalController {

    private final DespesaOperacionalService despesaOperacionalService;

    public DespesaOperacionalController(DespesaOperacionalService despesaOperacionalService) {
        this.despesaOperacionalService = despesaOperacionalService;
    }

    @PostMapping("/{mes}/{ano}")
    @Operation(
            summary = "Register operational expense",
            description = "Registers an operational expense for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Expense registered successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid expense data")
    })
    public DespesaOperacional cadastrar(
            @PathVariable Integer mes,
            @PathVariable Integer ano,
            @RequestBody @Valid DespesaOperacionalRequestDTO dto) {

        return despesaOperacionalService.cadastrar(mes, ano, dto);

    }

    @GetMapping("/{mes}/{ano}")
    @Operation(
            summary = "Get expenses by period",
            description = "Retrieves all operational expenses for a specific month and year"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Expenses retrieved successfully")
    })
    public List<DespesaOperacional> buscarPorPeriodo(
            @PathVariable Integer mes,
            @PathVariable Integer ano) {

        return despesaOperacionalService.buscarPorPeriodo(mes, ano);
    }

    @GetMapping
    @Operation(
            summary = "Get expense history",
            description = "Returns the history of all registered operational expenses"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Expense history retrieved successfully")
    })
    public List<DespesaOperacional> buscarHistorico() {

        return despesaOperacionalService.buscarHistorico();
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete operational expense",
            description = "Deletes an operational expense using its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Expense deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Expense not found")
    })
    public void excluirDespesa(@PathVariable Long id) {

        despesaOperacionalService.excluir(id);
    }

}

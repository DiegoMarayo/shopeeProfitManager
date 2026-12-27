package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.dto.ProdutoRequestDTO;
import com.diego.shopeeProfitManager.model.Produto;
import com.diego.shopeeProfitManager.service.ProdutoService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/produtos")
@Validated
@Tag(
        name = "Products",
        description = "Endpoints for product management"
)
public class ProdutoController {

    private final ProdutoService produtoService;

    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    @GetMapping
    @Operation(
            summary = "List all products",
            description = "Returns all products registered in the system"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Products retrieved successfully"),
            @ApiResponse(responseCode = "401", description = "Unauthorized - JWT token is missing or invalid")
    })
    public List<Produto> listarProduto() {
        return produtoService.listarProdutos();
    }

    @PostMapping
    @Operation(
            summary = "Register a new product",
            description = "Creates a new product in the system"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Product created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid product data"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<Produto> cadastrarProduto(@RequestBody @Valid ProdutoRequestDTO dto) {

        Produto produtoSalvo = produtoService.cadastrarProduto(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(produtoSalvo);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Find product by ID",
            description = "Retrieves a product using its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product found"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public Produto buscarProdutoPorId(@PathVariable @Positive(message = "O ID deve ser positivo.") Long id) {
        return produtoService.buscarProdutoPorId(id);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Update product",
            description = "Updates the information of an existing product"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Product updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid product data"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<Produto> atualizarProduto(@PathVariable @Positive(message = "O ID deve ser positivo.")
                                                        Long id, @RequestBody @Valid ProdutoRequestDTO dto) {
        Produto produtoAtualizado = produtoService.atualizarProduto(id, dto);

        return ResponseEntity.ok(produtoAtualizado);
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Delete product",
            description = "Deletes a product using its unique identifier"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Product deleted successfully"),
            @ApiResponse(responseCode = "404", description = "Product not found"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<Void> excluirProduto(@PathVariable @Positive(message = "O ID deve ser positivo.") Long id) {
        produtoService.excluirProduto(id);

        return ResponseEntity.noContent().build();
    }
}

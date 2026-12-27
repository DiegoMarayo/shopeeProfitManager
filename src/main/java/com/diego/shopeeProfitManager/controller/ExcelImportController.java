package com.diego.shopeeProfitManager.controller;

import com.diego.shopeeProfitManager.importacao.ExcelImportService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/api/importacoes")
@Tag(
        name = "Data Import",
        description = "Import of sales and performance data from Excel files"
)
public class ExcelImportController {

    private final ExcelImportService excelImportService;

    public ExcelImportController(ExcelImportService excelImportService) {
        this.excelImportService = excelImportService;
    }


    @PostMapping(value = "/excel", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(
            summary = "Import Excel file",
            description = "Uploads and processes an Excel file containing marketplace data"
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Excel file processed successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid or empty file"),
            @ApiResponse(responseCode = "401", description = "Unauthorized")
    })
    public ResponseEntity<String> importarExcel(
            @RequestParam("arquivo")
            @io.swagger.v3.oas.annotations.Parameter(
                    description = "Excel file to import",
                    required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE,
                            schema = @Schema(type = "string", format = "binary")
                    )
            )
            MultipartFile arquivo) {

        excelImportService.importarExcel(arquivo);

        return ResponseEntity.ok("Arquivo Excel recebido e processado com sucesso!");
    }

}

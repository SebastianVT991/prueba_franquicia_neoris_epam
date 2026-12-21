package com.web.franquiciasrest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.web.franquiciasrest.dto.request.FranquiciaRequestDTO;
import com.web.franquiciasrest.dto.response.FranquiciaResponseDTO;
import com.web.franquiciasrest.service.FranquiciaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/franquicias")
@RequiredArgsConstructor
@Tag(
        name = "Franquicias",
        description = "Operaciones para administrar franquicias"
)
public class FranquiciaController {

    private final FranquiciaService franquiciaService;

    @Operation(
            summary = "Crear franquicia",
            description = "Registra una nueva franquicia."
    )
    @PostMapping
    public Mono<ResponseEntity<FranquiciaResponseDTO>> crear(@Valid @RequestBody FranquiciaRequestDTO request) {

        return franquiciaService.crear(request)
                .map(response -> ResponseEntity
                                .status(HttpStatus.CREATED)
                                .body(response));

    }

    @Operation(summary = "Actualizar franquicia", description = "Modifica el nombre de una franquicia existente.")
    @PutMapping("/{id}")
    public Mono<ResponseEntity<FranquiciaResponseDTO>> actualizar(@PathVariable Long id, @Valid @RequestBody FranquiciaRequestDTO request) {

        return franquiciaService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

}

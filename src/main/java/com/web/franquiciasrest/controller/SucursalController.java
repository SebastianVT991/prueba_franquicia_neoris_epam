package com.web.franquiciasrest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import com.web.franquiciasrest.dto.request.SucursalRequestDTO;
import com.web.franquiciasrest.dto.response.SucursalResponseDTO;
import com.web.franquiciasrest.service.SucursalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(
        name = "Sucursales",
        description = "Operaciones para administrar sucursales de franquicias"
)
public class SucursalController {

    private final SucursalService sucursalService;

    @Operation(
            summary = "Crear sucursal",
            description = "Registra una sucursal dentro de una franquicia existente."
    )
    @PostMapping("/franquicias/{franquiciaId}/sucursales")
    public Mono<ResponseEntity<SucursalResponseDTO>> crear(@PathVariable Long franquiciaId, @Valid @RequestBody SucursalRequestDTO request) {

        return sucursalService.crear(franquiciaId, request)
                .map(response -> ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response));
    }

    @Operation(
            summary = "Actualizar sucursal",
            description = "Modifica una sucursal dentro de una franquicia."
    )
    @PutMapping("/sucursales/{id}")
    public Mono<ResponseEntity<SucursalResponseDTO>> actualizar(@PathVariable Long id, @Valid @RequestBody SucursalRequestDTO request) {

        return sucursalService.actualizar(id, request)
                .map(ResponseEntity::ok);
    }

}

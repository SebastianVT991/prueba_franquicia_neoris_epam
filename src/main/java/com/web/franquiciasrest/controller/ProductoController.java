package com.web.franquiciasrest.controller;

import com.web.franquiciasrest.dto.request.ProductoNombreRequestDTO;
import com.web.franquiciasrest.dto.request.ProductoRequestDTO;
import com.web.franquiciasrest.dto.request.StockRequestDTO;
import com.web.franquiciasrest.dto.response.ProductoMayorStockResponseDTO;
import com.web.franquiciasrest.dto.response.ProductoResponseDTO;
import com.web.franquiciasrest.service.ProductoService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class ProductoController {

    private final ProductoService productoService;

    @PostMapping("/sucursales/{sucursalId}/productos")
    public Mono<ResponseEntity<ProductoResponseDTO>> crear(@PathVariable Long sucursalId, @Valid @RequestBody ProductoRequestDTO request) {

        return productoService.crear(sucursalId, request)
                .map(response -> ResponseEntity
                                            .status(HttpStatus.CREATED)
                                            .body(response));

    }

    @DeleteMapping("/sucursales/{sucursalId}/productos/{productoId}")
    public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long sucursalId, @PathVariable Long productoId) {

        return productoService.eliminar(sucursalId, productoId)
                .thenReturn(ResponseEntity.noContent().build());
    }

    @PutMapping("/productos/{id}/stock")
    public Mono<ResponseEntity<ProductoResponseDTO>> actualizarStock(@PathVariable Long id, @Valid @RequestBody StockRequestDTO request) {

        return productoService.actualizarStock(id, request)
                .map(ResponseEntity::ok);

    }

    @PutMapping("/productos/{id}")
    public Mono<ResponseEntity<ProductoResponseDTO>> actualizarNombre(@PathVariable Long id, @Valid @RequestBody ProductoNombreRequestDTO request) {

        return productoService.actualizarNombre(id, request)
                .map(ResponseEntity::ok);
    }

    @GetMapping("/franquicias/{franquiciaId}/productos/mayor-stock")
    public Flux<ProductoMayorStockResponseDTO> obtenerMayorStockSucursal(@PathVariable Long franquiciaId) {

        return productoService.obtenerMayorStockSucursal(franquiciaId);
    }

}

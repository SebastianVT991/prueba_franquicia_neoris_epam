package com.web.franquiciasrest.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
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
@Tag(
        name = "Productos",
        description = "Operaciones para administrar productos y existencias"
)
public class ProductoController {

    private final ProductoService productoService;

    @Operation(
            summary = "Crear producto",
            description = "Registra un producto en una sucursal."
    )
    @PostMapping("/sucursales/{sucursalId}/productos")
    public Mono<ResponseEntity<ProductoResponseDTO>> crear(@PathVariable Long sucursalId, @Valid @RequestBody ProductoRequestDTO request) {

        return productoService.crear(sucursalId, request)
                .map(response -> ResponseEntity
                                            .status(HttpStatus.CREATED)
                                            .body(response));

    }

    @Operation(
            summary = "Elimina producto",
            description = "Elimina un producto de una sucursal."
    )
    @DeleteMapping("/sucursales/{sucursalId}/productos/{productoId}")
    public Mono<ResponseEntity<Void>> eliminar(@PathVariable Long sucursalId, @PathVariable Long productoId) {

        return productoService.eliminar(sucursalId, productoId)
                .thenReturn(ResponseEntity.noContent().build());
    }

    @Operation(
            summary = "Actualizar stock del producto",
            description = "Modifica el stock de un producto dentro de una sucursal."
    )
    @PutMapping("/productos/{id}/stock")
    public Mono<ResponseEntity<ProductoResponseDTO>> actualizarStock(@PathVariable Long id, @Valid @RequestBody StockRequestDTO request) {

        return productoService.actualizarStock(id, request)
                .map(ResponseEntity::ok);

    }

    @Operation(
            summary = "Actualizar nombre del producto",
            description = "Modifica el nombre de un producto dentro de una sucursal."
    )
    @PutMapping("/productos/{id}")
    public Mono<ResponseEntity<ProductoResponseDTO>> actualizarNombre(@PathVariable Long id, @Valid @RequestBody ProductoNombreRequestDTO request) {

        return productoService.actualizarNombre(id, request)
                .map(ResponseEntity::ok);
    }

    @Operation(
            summary = "Consultar productos con mayor stock",
            description = """
        Obtiene el producto o los productos con mayor stock
        en cada sucursal perteneciente a una franquicia.
        Si existe un empate en el stock máximo, devuelve
        todos los productos que comparten ese valor.
        """
    )
    @GetMapping("/franquicias/{franquiciaId}/productos/mayor-stock")
    public Flux<ProductoMayorStockResponseDTO> obtenerMayorStockSucursal(@PathVariable Long franquiciaId) {

        return productoService.obtenerMayorStockSucursal(franquiciaId);
    }

}

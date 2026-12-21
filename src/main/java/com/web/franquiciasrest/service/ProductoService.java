package com.web.franquiciasrest.service;

import com.web.franquiciasrest.dto.request.ProductoNombreRequestDTO;
import com.web.franquiciasrest.dto.request.ProductoRequestDTO;
import com.web.franquiciasrest.dto.request.StockRequestDTO;
import com.web.franquiciasrest.dto.response.ProductoMayorStockResponseDTO;
import com.web.franquiciasrest.dto.response.ProductoResponseDTO;
import com.web.franquiciasrest.exception.BusinessException;
import com.web.franquiciasrest.exception.ResourceNotFoundException;
import com.web.franquiciasrest.model.Producto;
import com.web.franquiciasrest.model.Sucursal;
import com.web.franquiciasrest.repository.FranquiciaRepository;
import com.web.franquiciasrest.repository.ProductoRepository;
import com.web.franquiciasrest.repository.SucursalRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;
    private final SucursalRepository sucursalRepository;
    private final FranquiciaRepository franquiciaRepository;

    public Mono<ProductoResponseDTO> crear(Long sucursalId, ProductoRequestDTO request) {

        return sucursalRepository.findById(sucursalId)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la sucursal con ID:" + sucursalId
                        )
                ))

                .flatMap(sucursal -> {

                    Producto producto = Producto.builder()
                            .nombre(request.getNombre().trim())
                            .stock(request.getStock())
                            .sucursalId(sucursal.getId())
                            .build();

                    return productoRepository.save(producto);
                })

                .map(this::convertirAResponse);
    }

    public Mono<Void> eliminar(
            Long sucursalId,
            Long productoId) {

        return sucursalRepository.findById(sucursalId)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la sucursal con ID: " + sucursalId
                        )
                ))

                .flatMap(sucursal ->
                        productoRepository.findById(productoId)

                                .switchIfEmpty(Mono.error(
                                        new ResourceNotFoundException(
                                                "No existe el producto con ID: "
                                                        + productoId
                                        )
                                ))

                                .flatMap(producto -> {

                                    if (!producto.getSucursalId()
                                            .equals(sucursal.getId())) {

                                        return Mono.error(
                                                new BusinessException(
                                                        "El producto no pertenece "
                                                                + "a la sucursal indicada"
                                                )
                                        );
                                    }

                                    return productoRepository
                                            .deleteById(productoId);
                                })
                );
    }

    public Mono<ProductoResponseDTO> actualizarStock(Long productoId, StockRequestDTO request) {

        return productoRepository.findById(productoId)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe el producto con ID: " + productoId
                        )
                ))

                .flatMap(producto -> {

                    producto.setStock(request.getStock());

                    return productoRepository.save(producto);
                })

                .map(this::convertirAResponse);
    }

    public Mono<ProductoResponseDTO> actualizarNombre(Long productoId, ProductoNombreRequestDTO request) {

        return productoRepository.findById(productoId)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe el producto con ID: " + productoId
                        )
                ))

                .flatMap(producto -> {

                    producto.setNombre(request.getNombre().trim());

                    return productoRepository.save(producto);
                })

                .map(this::convertirAResponse);
    }

    public Flux<ProductoMayorStockResponseDTO>
    obtenerMayorStockSucursal(Long franquiciaId) {

        return franquiciaRepository.findById(franquiciaId)

                .switchIfEmpty(Mono.error(
                        new ResourceNotFoundException(
                                "No existe la franquicia con ID: " + franquiciaId
                        )
                ))

                .flatMapMany(franquicia ->
                        sucursalRepository.findAllByFranquiciaId(
                                franquicia.getId()
                        )
                )

                .flatMap(this::obtenerProductosConMayorStock);
    }

    private Flux<ProductoMayorStockResponseDTO>
    obtenerProductosConMayorStock(Sucursal sucursal) {

        return productoRepository
                .findAllBySucursalId(sucursal.getId())

                .collectList()

                .flatMapMany(productos -> {

                    if (productos.isEmpty()) {
                        return Flux.empty();
                    }

                    Integer mayorStock = productos.stream()
                            .mapToInt(Producto::getStock)
                            .max()
                            .orElse(0);

                    return Flux.fromIterable(productos)

                            .filter(producto ->
                                    producto.getStock().equals(mayorStock)
                            )

                            .map(producto ->
                                    ProductoMayorStockResponseDTO.builder()
                                            .sucursalId(sucursal.getId())
                                            .nombreSucursal(sucursal.getNombre())
                                            .productoId(producto.getId())
                                            .nombreProducto(producto.getNombre())
                                            .stock(producto.getStock())
                                            .build()
                            );
                });
    }


    private ProductoResponseDTO convertirAResponse(
            Producto producto) {

        return ProductoResponseDTO.builder()
                .id(producto.getId())
                .nombre(producto.getNombre())
                .stock(producto.getStock())
                .sucursalId(producto.getSucursalId())
                .build();
    }

}

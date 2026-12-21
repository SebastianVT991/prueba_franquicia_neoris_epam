package com.web.franquiciasrest.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProductoMayorStockResponseDTO {

    private Long sucursalId;
    private String nombreSucursal;

    private Long productoId;
    private String nombreProducto;

    private Integer stock;

}

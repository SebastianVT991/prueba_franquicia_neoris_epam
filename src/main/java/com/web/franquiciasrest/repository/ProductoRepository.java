package com.web.franquiciasrest.repository;

import com.web.franquiciasrest.model.Producto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

@Repository
public interface ProductoRepository extends ReactiveCrudRepository<Producto, Long> {

    Flux<Producto> findAllBySucursalId(Long sucursalId);

}

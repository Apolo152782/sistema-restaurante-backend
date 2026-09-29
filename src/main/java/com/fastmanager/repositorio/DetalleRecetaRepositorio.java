package com.fastmanager.repositorio;

import com.fastmanager.entidad.DetalleReceta;
import com.fastmanager.entidad.Producto;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface DetalleRecetaRepositorio
                extends JpaRepository<DetalleReceta, UUID> {
        List<DetalleReceta> findByProducto(Producto producto);

        void deleteByProducto(Producto producto);

}

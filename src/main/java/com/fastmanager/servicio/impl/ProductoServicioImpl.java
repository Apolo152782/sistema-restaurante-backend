package com.fastmanager.servicio.impl;

import com.fastmanager.excepcion.RecursoNoEncontradoException;
import com.fastmanager.dto.producto.DetalleRecetaPeticion;
import com.fastmanager.dto.producto.DetalleRecetaRespuesta;
import com.fastmanager.dto.producto.ProductoRespuesta;
import com.fastmanager.dto.producto.RegistrarProductoPeticion;
import com.fastmanager.entidad.DetalleReceta;
import com.fastmanager.entidad.Producto;
import com.fastmanager.entidad.Ingrediente;
import com.fastmanager.repositorio.DetalleRecetaRepositorio;
import com.fastmanager.repositorio.ProductoRepositorio;
import com.fastmanager.servicio.IngredienteServicio;
import com.fastmanager.servicio.ProductoServicio;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

import com.fastmanager.dto.producto.ExtraProductoPeticion;
import com.fastmanager.dto.producto.ExtraProductoRespuesta;
import com.fastmanager.entidad.ExtraProducto;
import com.fastmanager.repositorio.ExtraProductoRepositorio;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductoServicioImpl implements ProductoServicio {

        private final ProductoRepositorio productoRepositorio;

        private final DetalleRecetaRepositorio detalleRecetaRepositorio;

        private final ExtraProductoRepositorio extraProductoRepositorio;

        private final IngredienteServicio ingredienteServicio;

        @Override
        public List<ProductoRespuesta> listar() {

                return productoRepositorio.findAllByOrderByFechaCreacionDesc()
                                .stream()
                                .map(this::convertirARespuesta)
                                .toList();

        }

        @Override
        public ProductoRespuesta obtenerPorId(UUID id) {

                Producto producto = productoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Producto no encontrado."));

                return convertirARespuesta(producto);

        }

        @Transactional
        @Override
        public ProductoRespuesta guardar(
                        RegistrarProductoPeticion peticion) {

                Producto producto = new Producto();

                producto.setName(peticion.getName());

                producto.setPrice(peticion.getPrice());

                producto.setCategory(peticion.getCategory());

                producto.setActive(peticion.getActive());

                producto = productoRepositorio.save(producto);

                for (DetalleRecetaPeticion item : peticion.getRecipe()) {

                        Ingrediente ingrediente = ingredienteServicio.obtenerPorId(
                                        item.getIngredienteId());

                        DetalleReceta detalle = new DetalleReceta();

                        detalle.setProducto(producto);

                        detalle.setIngrediente(ingrediente);

                        detalle.setCantidad(item.getCantidad());

                        detalleRecetaRepositorio.save(detalle);

                }

                for (ExtraProductoPeticion item : peticion.getExtras()) {

                        Ingrediente ingrediente = ingredienteServicio.obtenerPorId(
                                        item.getIngredienteId());

                        ExtraProducto extra = new ExtraProducto();

                        extra.setProducto(producto);
                        extra.setIngrediente(ingrediente);
                        extra.setCantidad(item.getCantidad());
                        extra.setPrecio(item.getPrice());

                        extraProductoRepositorio.save(extra);
                }

                return convertirARespuesta(producto);

        }

        @Transactional
        @Override
        public ProductoRespuesta actualizar(
                        UUID id,
                        RegistrarProductoPeticion peticion) {

                Producto producto = productoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Producto no encontrado."));

                producto.setName(peticion.getName());
                producto.setPrice(peticion.getPrice());
                producto.setCategory(peticion.getCategory());
                producto.setActive(peticion.getActive());

                producto = productoRepositorio.save(producto);

                detalleRecetaRepositorio.deleteByProducto(producto);

                extraProductoRepositorio.deleteByProducto(producto);

                for (DetalleRecetaPeticion item : peticion.getRecipe()) {

                        Ingrediente ingrediente = ingredienteServicio.obtenerPorId(
                                        item.getIngredienteId());

                        DetalleReceta detalle = new DetalleReceta();

                        detalle.setProducto(producto);
                        detalle.setIngrediente(ingrediente);
                        detalle.setCantidad(item.getCantidad());

                        detalleRecetaRepositorio.save(detalle);
                }

                for (ExtraProductoPeticion item : peticion.getExtras()) {

                        Ingrediente ingrediente = ingredienteServicio.obtenerPorId(
                                        item.getIngredienteId());

                        ExtraProducto extra = new ExtraProducto();

                        extra.setProducto(producto);
                        extra.setIngrediente(ingrediente);
                        extra.setCantidad(item.getCantidad());
                        extra.setPrecio(item.getPrice());

                        extraProductoRepositorio.save(extra);
                }

                return convertirARespuesta(producto);

        }

        @Transactional
        @Override
        public void eliminar(UUID id) {

                Producto producto = productoRepositorio.findById(id)
                                .orElseThrow(() -> new RecursoNoEncontradoException(
                                                "Producto no encontrado."));

                productoRepositorio.delete(producto);

        }

        private ProductoRespuesta convertirARespuesta(Producto producto) {

                ProductoRespuesta respuesta = new ProductoRespuesta();

                respuesta.setId(producto.getId());

                respuesta.setName(producto.getName());

                respuesta.setPrice(producto.getPrice());

                respuesta.setCategory(producto.getCategory());

                respuesta.setActive(producto.getActive());

                List<DetalleRecetaRespuesta> receta = detalleRecetaRepositorio.findByProducto(producto)
                                .stream()
                                .map(detalle -> {

                                        DetalleRecetaRespuesta dto = new DetalleRecetaRespuesta();

                                        dto.setIngredienteId(
                                                        detalle.getIngrediente().getId());

                                        dto.setIngredienteNombre(
                                                        detalle.getIngrediente().getName());

                                        dto.setCantidad(
                                                        detalle.getCantidad());

                                        return dto;

                                })
                                .toList();

                respuesta.setRecipe(receta);

                List<ExtraProductoRespuesta> extras = extraProductoRepositorio.findByProducto(producto)
                                .stream()
                                .map(extra -> {

                                        ExtraProductoRespuesta dto = new ExtraProductoRespuesta();

                                        dto.setId(extra.getId());

                                        dto.setIngredienteId(
                                                        extra.getIngrediente().getId());

                                        dto.setName(
                                                        extra.getIngrediente().getName());

                                        dto.setCantidad(
                                                        extra.getCantidad());

                                        dto.setPrice(
                                                        extra.getPrecio());

                                        return dto;

                                })
                                .toList();

                respuesta.setExtras(extras);

                return respuesta;

        }

}
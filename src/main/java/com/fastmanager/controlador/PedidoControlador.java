package com.fastmanager.controlador;

import com.fastmanager.dto.pedido.PedidoRespuesta;
import com.fastmanager.dto.pedido.RegistrarPagoPeticion;
import com.fastmanager.dto.pedido.RegistrarPedidoPeticion;
import com.fastmanager.servicio.PedidoServicio;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import com.fastmanager.dto.pedido.ActualizarEstadoPedidoPeticion;
import com.fastmanager.dto.pedido.AgregarTiempoPeticion;

import com.fastmanager.dto.pedido.IngredientePedidoRespuesta;

import java.util.List;
import java.util.UUID;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api/pedidos")
@RequiredArgsConstructor
public class PedidoControlador {

    private final PedidoServicio pedidoServicio;

    @GetMapping
    public List<PedidoRespuesta> listarPedidos() {

        return pedidoServicio.listarPedidos();

    }

    @GetMapping("/{id}/ingredientes")
    public List<IngredientePedidoRespuesta> obtenerIngredientesPedido(
            @PathVariable UUID id) {

        return pedidoServicio.obtenerIngredientesPedido(id);

    }

    @PostMapping
    public PedidoRespuesta registrarPedido(
            @RequestBody RegistrarPedidoPeticion peticion) {

        return pedidoServicio.registrarPedido(peticion);

    }

    @PutMapping("/{id}")
    public PedidoRespuesta actualizarPedido(
            @PathVariable UUID id,
            @RequestBody RegistrarPedidoPeticion peticion) {

        return pedidoServicio.actualizarPedido(
                id,
                peticion);

    }

    @DeleteMapping("/{id}")
    public void eliminarPedido(
            @PathVariable("id") String id) {

        pedidoServicio.eliminarPedido(id);

    }

    @PutMapping("/{id}/estado")
    public PedidoRespuesta actualizarEstadoPedido(
            @PathVariable("id") String id,
            @RequestBody ActualizarEstadoPedidoPeticion peticion) {

        return pedidoServicio.actualizarEstadoPedido(
                id,
                peticion.getStatus());

    }

    @PutMapping("/{id}/pago")
    public PedidoRespuesta registrarPago(
            @PathVariable UUID id,
            @RequestBody RegistrarPagoPeticion peticion) {

        return pedidoServicio.registrarPago(id, peticion);

    }

    @PutMapping("/{id}/tiempo")
    public PedidoRespuesta agregarTiempo(
            @PathVariable UUID id,
            @RequestBody AgregarTiempoPeticion peticion) {

        return pedidoServicio.agregarTiempo(
                id,
                peticion);

    }

    @PutMapping("/{id}/cancelar-mantener-venta")
    public PedidoRespuesta cancelarManteniendoParaVenta(
            @PathVariable UUID id) {

        return pedidoServicio.cancelarManteniendoParaVenta(id);
    }
}
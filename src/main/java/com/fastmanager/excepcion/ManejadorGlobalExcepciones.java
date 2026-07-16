package com.fastmanager.excepcion;

import org.springframework.web.bind.MethodArgumentNotValidException;

import java.util.HashMap;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

        @ExceptionHandler(RecursoDuplicadoException.class)
        public ResponseEntity<RespuestaError> manejarRecursoDuplicado(
                        RecursoDuplicadoException excepcion) {

                RespuestaError respuesta = new RespuestaError(
                                LocalDateTime.now(),
                                HttpStatus.CONFLICT.value(),
                                "Recurso duplicado",
                                excepcion.getMessage());

                return ResponseEntity
                                .status(HttpStatus.CONFLICT)
                                .body(respuesta);

        }

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<Map<String, Object>> manejarErroresValidacion(
                        MethodArgumentNotValidException excepcion) {

                Map<String, String> errores = new HashMap<>();

                excepcion.getBindingResult()
                                .getFieldErrors()
                                .forEach(error -> errores.put(
                                                error.getField(),
                                                error.getDefaultMessage()));

                Map<String, Object> respuesta = new HashMap<>();

                respuesta.put("fecha", LocalDateTime.now());

                respuesta.put("codigo", HttpStatus.BAD_REQUEST.value());

                respuesta.put("error", "Error de validación");

                respuesta.put("mensajes", errores);

                return ResponseEntity
                                .badRequest()
                                .body(respuesta);

        }

}
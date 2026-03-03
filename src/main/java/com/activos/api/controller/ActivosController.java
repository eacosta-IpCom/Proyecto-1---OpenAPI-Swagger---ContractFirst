package com.activos.api.controller;

import com.activos.api.generated.ActivosApi;
import com.activos.api.generated.model.ActivoRequest;
import com.activos.api.generated.model.ActivoResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
public class ActivosController implements ActivosApi {

    private final List<ActivoResponse> activos = new ArrayList<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    @Override
    public ResponseEntity<List<ActivoResponse>> activosGet() {
        return ResponseEntity.ok(activos);
    }

    @Override
    public ResponseEntity<ActivoResponse> activosPost(ActivoRequest activoRequest) {

        ActivoResponse nuevo = new ActivoResponse();
        nuevo.setId(idGenerator.getAndIncrement());
        nuevo.setNombre(activoRequest.getNombre());
        nuevo.setCriticidad(activoRequest.getCriticidad());

        activos.add(nuevo);

        return ResponseEntity.status(201).body(nuevo);
    }

    @Override
    public ResponseEntity<ActivoResponse> activosIdGet(Long id) {
        return activos.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst()
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Override
    public ResponseEntity<Void> activosIdDelete(Long id) {

        boolean eliminado = activos.removeIf(a -> a.getId().equals(id));

        if (eliminado) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
package com.ddiaz.tesis.controller;

import com.ddiaz.tesis.dto.NotificacionDTO;
import com.ddiaz.tesis.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Sinks;

@RestController
@CrossOrigin(origins = {"http://localhost:5173", "http://localhost:5174"})
@RequiredArgsConstructor
@RequestMapping("/api/v1/not")
@Slf4j
public class NotificationController {

    private final NotificationService notificationService;

    // 🔥 Stream SSE
    private final Sinks.Many<NotificacionDTO> sink =
            Sinks.many().multicast().directBestEffort();

    @PostMapping
    public ResponseEntity<NotificacionDTO> crearPago(@RequestBody NotificacionDTO pago) {

        log.info("Pago móvil recibido: {}", pago);

        // Guardar en BD
        NotificacionDTO createdNotification = notificationService.createNotification(pago);

        // ⚡ Emitir notificación por SSE
        sink.tryEmitNext(createdNotification);

        return ResponseEntity.status(201).body(createdNotification);
    }

    // 🔥 Stream SSE siempre abierto
    @GetMapping(value = "/stream", produces = MediaType.TEXT_EVENT_STREAM_VALUE)
    public Flux<NotificacionDTO> streamNotificaciones() {
        return sink.asFlux();
    }
}

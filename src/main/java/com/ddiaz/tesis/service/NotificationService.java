package com.ddiaz.tesis.service;

import com.ddiaz.tesis.dto.NotificacionDTO;
import com.ddiaz.tesis.model.Notification;
import com.ddiaz.tesis.repository.NotificationRepository;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
@Slf4j
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public NotificacionDTO createNotification(NotificacionDTO request) {

        log.info("Creando notificacion");

        Notification notification = new Notification();
        notification.setCodigo(request.codigo());
        notification.setFecha(request.fecha());
        notification.setHora(request.hora());
        notification.setCodigoMoneda(request.codigoMoneda());
        notification.setMonto(request.monto());
        notification.setTipo(request.tipo());
        notification.setReferenciaBancoOrigen(request.referenciaBancoOrigen());
        notification.setBancoOrigen(request.bancoOrigen());
        notification.setBancoDestino(request.bancoDestino());
        notification.setNumCliente(request.numCliente());
        notification.setCuentaOrigen(request.cuentaOrigen());
        notification.setCuentaDestino(request.cuentaDestino());
        notification.setIdComercio(request.idComercio());
        notification.setConcepto(request.concepto());

        Notification savedNotification = notificationRepository.save(notification);

        return request;

    }
}

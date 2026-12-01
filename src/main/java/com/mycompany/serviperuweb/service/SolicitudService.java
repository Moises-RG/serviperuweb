package com.mycompany.serviperuweb.service;

import com.mycompany.serviperuweb.model.SolicitudForm;
import com.mycompany.serviperuweb.repository.SolicitudRepository;
import java.util.Set;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SolicitudService {

    private static final Set<String> ESTADOS_VALIDOS = Set.of("PENDIENTE", "EN_PROCESO", "ATENDIDO");

    private final SolicitudRepository solicitudRepository;

    public SolicitudService(SolicitudRepository solicitudRepository) {
        this.solicitudRepository = solicitudRepository;
    }

    public void registrar(SolicitudForm solicitud) {
        if (solicitud.getEstado() == null || solicitud.getEstado().isEmpty()) {
            solicitud.setEstado("PENDIENTE");
        }
        solicitudRepository.save(solicitud);
    }

    public long cantidadRegistrada() {
        return solicitudRepository.count();
    }
    public List<SolicitudForm> listarTodas() {
        return solicitudRepository.findAll(); 
    }
    @Transactional
    public void actualizarEstado(Long id, String nuevoEstado) {
        if (nuevoEstado == null || !ESTADOS_VALIDOS.contains(nuevoEstado)) {
            throw new IllegalArgumentException("El estado indicado no es válido.");
        }
        solicitudRepository.actualizarEstado(id, nuevoEstado);
    }

    public void eliminarPorId(Long id) {
        if (solicitudRepository.existsById(id)) {
            solicitudRepository.deleteById(id);
        }
    }
}

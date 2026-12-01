package com.mycompany.serviperuweb.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

@Entity
@Table(name = "solicitudes")
public class SolicitudForm {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull(message = "Seleccione una fecha de atención.")
    @FutureOrPresent(message = "La fecha no puede estar en el pasado.")
    private LocalDate fecha;

    @NotBlank(message = "Ingrese el nombre del solicitante.")
    private String remitente;

    @NotBlank(message = "Seleccione un distrito.")
    private String distrito;

    @NotBlank(message = "Seleccione una especialidad.")
    private String tipoServicio;

    @NotBlank(message = "Describa el problema.")
    private String asunto;

    private String estado = "PENDIENTE";

    public SolicitudForm() {
    }

    // Getters y Setters
    public Long getId() { 
        return id; 
    }
    
    public void setId(Long id) { 
        this.id = id; 
    }

    public LocalDate getFecha() { 
        return fecha; 
    }
    
    public void setFecha(LocalDate fecha) { 
        this.fecha = fecha; 
    }

    public String getRemitente() { 
        return remitente; 
    }
    
    public void setRemitente(String remitente) { 
        this.remitente = remitente; 
    }

    public String getDistrito() { 
        return distrito; 
    }
    
    public void setDistrito(String distrito) { 
        this.distrito = distrito; 
    }

    public String getTipoServicio() { 
        return tipoServicio; 
    }
    
    public void setTipoServicio(String tipoServicio) { 
        this.tipoServicio = tipoServicio; 
    }

    public String getAsunto() { 
        return asunto; 
    }
    
    public void setAsunto(String asunto) { 
        this.asunto = asunto; 
    }

    public String getEstado() { 
        return estado; 
    }
    
    public void setEstado(String estado) { 
        this.estado = estado; 
    }
}
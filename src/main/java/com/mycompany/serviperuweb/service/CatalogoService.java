package com.mycompany.serviperuweb.service;

import com.mycompany.serviperuweb.model.Tarifa;
import com.mycompany.serviperuweb.model.Tecnico;
import java.math.BigDecimal;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CatalogoService {
    public List<Tecnico> listarTecnicos() {
        return List.of(
            new Tecnico("Juan Carlos Pérez", "Gasfitería y plomería", "Los Olivos, SMP y Comas", "4.9 / 5.0 (42 reseñas)", "bi-droplet-fill"),
            new Tecnico("Roberto Mendoza", "Albañilería y enchapados", "Surco, Miraflores y San Borja", "4.8 / 5.0 (28 reseñas)", "bi-bricks"),
            new Tecnico("Miguel Ángel Prado", "Electricidad residencial", "San Miguel, Pueblo Libre y Ate", "4.7 / 5.0 (35 reseñas)", "bi-lightning-charge-fill")
        );
    }
    public List<Tarifa> listarTarifas() {
        return List.of(
            new Tarifa("Gasfitería", "Reparación de fuga simple en grifería o cañería", "1 a 2 horas", new BigDecimal("50.00")),
            new Tarifa("Gasfitería", "Instalación de terma eléctrica o a gas", "2 a 3 horas", new BigDecimal("120.00")),
            new Tarifa("Albañilería", "Enchapado de mayólica o porcelanato (por m²)", "Por jornada", new BigDecimal("35.00")),
            new Tarifa("Albañilería", "Tarrajeo y resane de muros", "Por jornada", new BigDecimal("80.00")),
            new Tarifa("Electricidad", "Diagnóstico e instalación de tablero eléctrico", "2 a 4 horas", new BigDecimal("110.00"))
        );
    }
}

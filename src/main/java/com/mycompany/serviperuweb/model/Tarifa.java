package com.mycompany.serviperuweb.model;

import java.math.BigDecimal;

public record Tarifa(String especialidad, String descripcion, String tiempoEstimado, BigDecimal precioBase) { }

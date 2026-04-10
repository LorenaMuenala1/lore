package com.programacion.avanzada.servicios.dto;

import com.programacion.avanzada.db.Task;

public record TareasPrioridad(Task.Priority priority, Long cantidadTotal) {
}

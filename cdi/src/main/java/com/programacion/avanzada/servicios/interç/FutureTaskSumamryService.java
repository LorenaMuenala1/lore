package com.programacion.avanzada.servicios.interç;

import com.programacion.avanzada.servicios.dto.LastTask;
import com.programacion.avanzada.servicios.dto.TareasPrioridad;
import com.programacion.avanzada.servicios.dto.TaskSummary;
import com.programacion.avanzada.servicios.dto.UsuarioTareasCompletadas;

import java.time.LocalDateTime;
import java.util.List;
import java.util.concurrent.Future;

public interface FutureTaskSumamryService {
    Future<List<UsuarioTareasCompletadas>> tareasCompletadas();
    Future<List<TaskSummary>> taskSummary(LocalDateTime fechaLimite);
    Future<List<UsuarioTareasCompletadas>> tareasHigh();
    Future<List<LastTask>> ultimaTarea();
    Future<List<TareasPrioridad>> totalTareas();
}

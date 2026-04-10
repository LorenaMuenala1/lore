package com.programacion.avanzada.servicios.interç;

import com.programacion.avanzada.servicios.dto.LastTask;
import com.programacion.avanzada.servicios.dto.TareasPrioridad;
import com.programacion.avanzada.servicios.dto.TaskSummary;
import com.programacion.avanzada.servicios.dto.UsuarioTareasCompletadas;

import java.time.LocalDateTime;
import java.util.List;

public interface TaskSummaryService {
    List<UsuarioTareasCompletadas> tareasCompletadas();
    List<TaskSummary> taskSummary(LocalDateTime fechaLimite);
    List<UsuarioTareasCompletadas> tareasHigh();
    List<LastTask> ultimaTarea();
    List<TareasPrioridad> totalTareas();

}

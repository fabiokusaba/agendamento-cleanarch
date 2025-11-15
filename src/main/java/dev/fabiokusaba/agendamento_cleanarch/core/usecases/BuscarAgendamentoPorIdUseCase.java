package dev.fabiokusaba.agendamento_cleanarch.core.usecases;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;

public interface BuscarAgendamentoPorIdUseCase {
    Agendamento execute(Long id);
}

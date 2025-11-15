package dev.fabiokusaba.agendamento_cleanarch.core.usecases;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;

public interface ConcluirAgendamentoUseCase {
    Agendamento execute(Long id);
}

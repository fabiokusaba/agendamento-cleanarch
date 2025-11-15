package dev.fabiokusaba.agendamento_cleanarch.core.usecases.impl;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;
import dev.fabiokusaba.agendamento_cleanarch.core.gateway.AgendamentoGateway;
import dev.fabiokusaba.agendamento_cleanarch.core.usecases.CancelarAgendamentoUseCase;

public class CancelarAgendamentoUseCaseImpl implements CancelarAgendamentoUseCase {
    private final AgendamentoGateway agendamentoGateway;

    public CancelarAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Long id) {
        var agendamento = agendamentoGateway.buscarAgendamentoPorId(id);
        if (agendamento == null) {
            throw new IllegalArgumentException("Agendamento não encontrado.");
        }
        return agendamentoGateway.cancelarAgendamento(agendamento.id());
    }
}

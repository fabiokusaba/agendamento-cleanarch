package dev.fabiokusaba.agendamento_cleanarch.core.usecases.impl;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;
import dev.fabiokusaba.agendamento_cleanarch.core.gateway.AgendamentoGateway;
import dev.fabiokusaba.agendamento_cleanarch.core.usecases.AtualizarAgendamentoUseCase;

import java.time.LocalDateTime;

public class AtualizarAgendamentoUseCaseImpl implements AtualizarAgendamentoUseCase {
    private final AgendamentoGateway agendamentoGateway;

    public AtualizarAgendamentoUseCaseImpl(AgendamentoGateway agendamentoGateway) {
        this.agendamentoGateway = agendamentoGateway;
    }

    @Override
    public Agendamento execute(Agendamento agendamento) {
        var agendamentoExistente = agendamentoGateway.buscarAgendamentoPorId(agendamento.id());
        if (agendamentoExistente == null) {
            throw new IllegalArgumentException("Agendamento não encontrado.");
        }
        return agendamentoGateway.atualizarAgendamento(new Agendamento(
                agendamentoExistente.id(),
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.status(),
                agendamento.usuario(),
                agendamento.criadoEm(),
                LocalDateTime.now())
        );
    }
}

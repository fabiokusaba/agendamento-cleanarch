package dev.fabiokusaba.agendamento_cleanarch.core.gateway;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;

public interface AgendamentoGateway {
    Agendamento criarAgendamento(Agendamento agendamento);
    Agendamento buscarAgendamentoPorId(Long id);
    Agendamento atualizarAgendamento(Agendamento agendamento);
    Agendamento cancelarAgendamento(Long id);
    Agendamento concluirAgendamento(Long id);
}

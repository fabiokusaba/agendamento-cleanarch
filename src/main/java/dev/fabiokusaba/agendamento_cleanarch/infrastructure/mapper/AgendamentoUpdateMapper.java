package dev.fabiokusaba.agendamento_cleanarch.infrastructure.mapper;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;
import dev.fabiokusaba.agendamento_cleanarch.core.enums.StatusAgendamento;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.dto.AgendamentoUpdateRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoUpdateMapper {
    public AgendamentoUpdateRequest toDto(Agendamento agendamento) {
        return new AgendamentoUpdateRequest(
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim()
        );
    }

    public Agendamento merge(Agendamento agendamentoExistente, AgendamentoUpdateRequest agendamentoUpdateRequest) {
        return new Agendamento(
                agendamentoExistente.id(),
                agendamentoUpdateRequest.titulo() != null ? agendamentoUpdateRequest.titulo() : agendamentoExistente.titulo(),
                agendamentoUpdateRequest.descricao() != null ? agendamentoUpdateRequest.descricao() : agendamentoExistente.descricao(),
                agendamentoUpdateRequest.dataInicio() != null ? agendamentoUpdateRequest.dataInicio() : agendamentoExistente.dataInicio(),
                agendamentoUpdateRequest.dataFim() != null ? agendamentoUpdateRequest.dataFim() : agendamentoExistente.dataFim(),
                agendamentoExistente.status(),
                agendamentoExistente.usuario(),
                agendamentoExistente.criadoEm(),
                LocalDateTime.now()
        );
    }

    public Agendamento toEntity(AgendamentoUpdateRequest agendamentoUpdateRequest) {
        return new Agendamento(
                null,
                agendamentoUpdateRequest.titulo(),
                agendamentoUpdateRequest.descricao(),
                agendamentoUpdateRequest.dataInicio(),
                agendamentoUpdateRequest.dataFim(),
                StatusAgendamento.AGENDADO,
                null,
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
}

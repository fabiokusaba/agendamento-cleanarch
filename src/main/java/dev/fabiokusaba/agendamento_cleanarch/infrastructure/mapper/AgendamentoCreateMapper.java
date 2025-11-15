package dev.fabiokusaba.agendamento_cleanarch.infrastructure.mapper;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;
import dev.fabiokusaba.agendamento_cleanarch.core.enums.StatusAgendamento;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.dto.AgendamentoCreateRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoCreateMapper {
    public AgendamentoCreateRequest toDto(Agendamento agendamento) {
        return new AgendamentoCreateRequest(
                agendamento.titulo(),
                agendamento.descricao(),
                agendamento.dataInicio(),
                agendamento.dataFim(),
                agendamento.usuario()
        );
    }

    public Agendamento toEntity(AgendamentoCreateRequest request) {
        return new Agendamento(
                null,
                request.titulo(),
                request.descricao(),
                request.dataInicio(),
                request.dataFim(),
                StatusAgendamento.AGENDADO,
                request.usuario(),
                LocalDateTime.now(),
                LocalDateTime.now()
        );
    }
}

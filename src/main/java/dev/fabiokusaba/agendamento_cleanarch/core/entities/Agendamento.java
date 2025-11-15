package dev.fabiokusaba.agendamento_cleanarch.core.entities;

import dev.fabiokusaba.agendamento_cleanarch.core.enums.StatusAgendamento;

import java.time.LocalDateTime;

public record Agendamento(
        Long id,
        String titulo,
        String descricao,
        LocalDateTime dataInicio,
        LocalDateTime dataFim,
        StatusAgendamento status,
        String usuario,
        LocalDateTime criadoEm,
        LocalDateTime atualizadoEm


) {

}

package dev.fabiokusaba.agendamento_cleanarch.infrastructure.gateway;

import dev.fabiokusaba.agendamento_cleanarch.core.entities.Agendamento;
import dev.fabiokusaba.agendamento_cleanarch.core.enums.StatusAgendamento;
import dev.fabiokusaba.agendamento_cleanarch.core.gateway.AgendamentoGateway;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.mapper.AgendamentoEntityMapper;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.persistence.AgendamentoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class AgendamentoRepositoryGateway implements AgendamentoGateway {
    private final AgendamentoRepository agendamentoRepository;
    private final AgendamentoEntityMapper agendamentoEntityMapper;

    public AgendamentoRepositoryGateway(AgendamentoRepository agendamentoRepository, AgendamentoEntityMapper agendamentoEntityMapper) {
        this.agendamentoRepository = agendamentoRepository;
        this.agendamentoEntityMapper = agendamentoEntityMapper;
    }

    @Override
    public Agendamento criarAgendamento(Agendamento agendamento) {
        validarIntervalo(agendamento.dataInicio(), agendamento.dataFim());
        checarConflito(agendamento.usuario(), agendamento.dataInicio(), agendamento.dataFim(), agendamento.id());
        var agendamentoEntity = agendamentoRepository.save(agendamentoEntityMapper.toEntity(agendamento));
        return agendamentoEntityMapper.toDomain(agendamentoEntity);
    }

    @Override
    public Agendamento buscarAgendamentoPorId(Long id) {
        return agendamentoRepository.findById(id)
                .map(agendamentoEntityMapper::toDomain)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));
    }

    @Override
    public Agendamento atualizarAgendamento(Agendamento agendamento) {
        var agendamentoAtualizado = agendamentoRepository.save(agendamentoEntityMapper.toEntity(agendamento));
        return agendamentoEntityMapper.toDomain(agendamentoAtualizado);
    }

    @Override
    public Agendamento cancelarAgendamento(Long id) {
        var agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));
        agendamento.setStatus(StatusAgendamento.CANCELADO);
        agendamento.setAtualizadoEm(LocalDateTime.now());
        agendamentoRepository.save(agendamento);
        return agendamentoEntityMapper.toDomain(agendamento);
    }

    @Override
    public Agendamento concluirAgendamento(Long id) {
        var agendamento = agendamentoRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Agendamento não encontrado."));
        agendamento.setStatus(StatusAgendamento.CONCLUIDO);
        agendamento.setAtualizadoEm(LocalDateTime.now());
        agendamentoRepository.save(agendamento);
        return agendamentoEntityMapper.toDomain(agendamento);
    }

    private void validarIntervalo(LocalDateTime inicio, LocalDateTime fim) {
        if (inicio == null || fim == null || !inicio.isBefore(fim)) {
            throw new IllegalArgumentException("Intervalo inválido: data de início precisa ser anterior a data fim.");
        }
    }

    private void checarConflito(String usuario, LocalDateTime inicio, LocalDateTime fim, Long ignoreId) {
        var existeConflito = agendamentoRepository.existsConflictingAgendamento(usuario, inicio, fim, ignoreId);
        if (existeConflito) {
            throw new IllegalArgumentException("Conflito de agenda: período agendado indisponível.");
        }
    }
}

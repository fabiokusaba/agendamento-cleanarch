package dev.fabiokusaba.agendamento_cleanarch.infrastructure.presentation;

import dev.fabiokusaba.agendamento_cleanarch.core.usecases.*;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.dto.AgendamentoCreateRequest;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.dto.AgendamentoResponse;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.dto.AgendamentoUpdateRequest;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.mapper.AgendamentoCreateMapper;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.mapper.AgendamentoResponseMapper;
import dev.fabiokusaba.agendamento_cleanarch.infrastructure.mapper.AgendamentoUpdateMapper;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/agendamentos")
public class AgendamentoController {
    private final CriarAgendamentoUseCase criarAgendamentoUseCase;
    private final BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase;
    private final AtualizarAgendamentoUseCase atualizarAgendamentoUseCase;
    private final CancelarAgendamentoUseCase cancelarAgendamentoUseCase;
    private final ConcluirAgendamentoUseCase concluirAgendamentoUseCase;
    private final AgendamentoCreateMapper agendamentoCreateMapper;
    private final AgendamentoResponseMapper agendamentoResponseMapper;
    private final AgendamentoUpdateMapper agendamentoUpdateMapper;

    public AgendamentoController(CriarAgendamentoUseCase criarAgendamentoUseCase,
                                 BuscarAgendamentoPorIdUseCase buscarAgendamentoPorIdUseCase,
                                 AtualizarAgendamentoUseCase atualizarAgendamentoUseCase,
                                 CancelarAgendamentoUseCase cancelarAgendamentoUseCase,
                                 ConcluirAgendamentoUseCase concluirAgendamentoUseCase,
                                 AgendamentoCreateMapper agendamentoCreateMapper,
                                 AgendamentoResponseMapper agendamentoResponseMapper,
                                 AgendamentoUpdateMapper agendamentoUpdateMapper) {
        this.criarAgendamentoUseCase = criarAgendamentoUseCase;
        this.buscarAgendamentoPorIdUseCase = buscarAgendamentoPorIdUseCase;
        this.atualizarAgendamentoUseCase = atualizarAgendamentoUseCase;
        this.cancelarAgendamentoUseCase = cancelarAgendamentoUseCase;
        this.concluirAgendamentoUseCase = concluirAgendamentoUseCase;
        this.agendamentoCreateMapper = agendamentoCreateMapper;
        this.agendamentoResponseMapper = agendamentoResponseMapper;
        this.agendamentoUpdateMapper = agendamentoUpdateMapper;
    }

    @PostMapping
    public ResponseEntity<Map<String, Object>> criarAgendamento(@Valid @RequestBody AgendamentoCreateRequest request) {
        var agendamentoCriado = criarAgendamentoUseCase.execute(agendamentoCreateMapper.toEntity(request));
        var response = Map.of("mensagem", "Agendamento criado com sucesso.",
                "agendamento", agendamentoResponseMapper.toDto(agendamentoCriado));
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<AgendamentoResponse> buscarAgendamentoPorId(@PathVariable Long id) {
        var agendamento = buscarAgendamentoPorIdUseCase.execute(id);
        return ResponseEntity.ok(agendamentoResponseMapper.toDto(agendamento));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Map<String, Object>> atualizarAgendamento(@PathVariable Long id,
                                                                    @Valid @RequestBody AgendamentoUpdateRequest request) {
        var agendamentoExistente = buscarAgendamentoPorIdUseCase.execute(id);
        var agendamentoAtualizado = atualizarAgendamentoUseCase.execute(agendamentoUpdateMapper.merge(agendamentoExistente, request));
        var response = Map.of("mensagem", "Agendamento atualizado com sucesso.",
                "agendamento", agendamentoResponseMapper.toDto(agendamentoAtualizado));
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Map<String, Object>> cancelarAgendamento(@PathVariable Long id) {
        var agendamento = cancelarAgendamentoUseCase.execute(id);
        var response = Map.of("mensagem", "Agendamento cancelado com sucesso.",
                "agendamento", agendamentoResponseMapper.toDto(agendamento));
        return ResponseEntity.ok(response);
    }

    @PatchMapping("/{id}/concluir")
    public ResponseEntity<Map<String, Object>> concluirAgendamento(@PathVariable Long id) {
        var agendamento = concluirAgendamentoUseCase.execute(id);
        var response = Map.of("mensagem", "Agendamento concluído com sucesso.",
                "agendamento", agendamentoResponseMapper.toDto(agendamento));
        return ResponseEntity.ok(response);
    }
}

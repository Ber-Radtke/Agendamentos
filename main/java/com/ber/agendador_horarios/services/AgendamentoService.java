package com.ber.agendador_horarios.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.ber.agendador_horarios.infrastructure.entity.Agendamento;
import com.ber.agendador_horarios.infrastructure.repository.AgendamentoRepository;

import lombok.RequiredArgsConstructor;

@RestController("/agendamentos")
@Service
@RequiredArgsConstructor

public class AgendamentoService {

    private final AgendamentoRepository agendamentoRepository;

    public Agendamento salvarAgendamento(Agendamento agendamento) {
        
        LocalDateTime horaAgendamento = agendamento.getDataHoraAgendamento();
    }
}

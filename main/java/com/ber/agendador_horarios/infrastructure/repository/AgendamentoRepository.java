package com.ber.agendador_horarios.infrastructure.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ber.agendador_horarios.infrastructure.entity.Agendamento;

import java.time.LocalDateTime;

public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {

    Agendamento findByServicoAndDataHoraAgendamentoBetween(String servico, LocalDateTime dataHoraInicio, LocalDateTime dataHoraFinal);
}

package cl.duoc.agenda.service;

import cl.duoc.agenda.dto.AgendaRequestDto;
import cl.duoc.agenda.dto.AgendaResponseDto;
import cl.duoc.agenda.model.Agenda;

import java.util.List;

public interface AgendaService {
    List<AgendaResponseDto> findAll();
    AgendaResponseDto findById(Long id);
    List<AgendaResponseDto> findByDoctorId(Long doctorId);
    List<AgendaResponseDto> findByDoctorIdAndPatientId(Long doctorId, Long patientId);
    List<AgendaResponseDto> findByPatientId(Long patientId);
    AgendaResponseDto create(AgendaRequestDto agenda);
    AgendaResponseDto update(AgendaRequestDto agenda);
    boolean delete(Long id);
}

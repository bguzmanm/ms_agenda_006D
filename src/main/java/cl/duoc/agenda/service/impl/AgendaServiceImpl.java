package cl.duoc.agenda.service.impl;

import cl.duoc.agenda.dto.AgendaRequestDto;
import cl.duoc.agenda.dto.AgendaResponseDto;
import cl.duoc.agenda.model.Agenda;
import cl.duoc.agenda.repository.AgendaRepository;
import cl.duoc.agenda.service.AgendaService;
import cl.duoc.agenda.service.apis.DoctorClient;
import cl.duoc.agenda.service.apis.PatientClient;
import lombok.RequiredArgsConstructor;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Log4j2
public class AgendaServiceImpl implements AgendaService {

    private final AgendaRepository repository;
    private final DoctorClient doctorClient;
    private final PatientClient patientClient;

    private AgendaResponseDto toDto(Agenda entity) {
        return new AgendaResponseDto(
                entity.getId(),
                entity.getPatientId(),
                entity.getDoctorId(),
                entity.getDate()
        );
    }

    private Agenda toEntity(AgendaResponseDto dto) {
        return new Agenda(
                dto.getId(),
                dto.getPatientId(),
                dto.getDoctorId(),
                dto.getDate()
        );
    }

    private Agenda toEntity(AgendaRequestDto dto) {
        return new Agenda(
                dto.getId(), dto.getPatientId(), dto.getDoctorId(), dto.getDate()
        );
    }

    @Override
    public List<AgendaResponseDto> findAll() {
        return repository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    public AgendaResponseDto findById(Long id) {
        return repository.findById(id).map(this::toDto).orElse(null);
    }

    @Override
    public List<AgendaResponseDto> findByDoctorId(Long doctorId) {
        if (doctorClient.findById(doctorId) == null) {
            log.warn("Doctor not found with id {}", doctorId);
            return null;
        }
        // validar que doctor {doctorId} existe en el microservicio de doctores.
        return repository.findByDoctorId(doctorId).stream().map(this::toDto).toList();
    }

    @Override
    public List<AgendaResponseDto> findByDoctorIdAndPatientId(Long doctorId, Long patientId) {
        return repository.findByDoctorIdAndPatientId(doctorId, patientId).stream().map(this::toDto).toList();
    }

    @Override
    public List<AgendaResponseDto> findByPatientId(Long patientId) {
        if (patientClient.findById(patientId) == null) {
            log.warn("Patient not found with id {}", patientId);
            return null;
        }
        return repository.findByPatientId(patientId).stream().map(this::toDto).toList();
    }

    @Override
    public AgendaResponseDto create(AgendaRequestDto dto) {
        // validar que exista el doctor.
        // validar que exista el paciente
        // validar que exista disponibilidad.
        if (doctorClient.findById(dto.getDoctorId()) == null) {
            log.warn("Doctor not found with id {}", dto.getDoctorId());
            return null;
        }
        if (patientClient.findById(dto.getPatientId()) == null) {
            log.warn("Patient not found with id {}", dto.getPatientId());
            return null;
        }
        return this.toDto(repository.save(toEntity(dto)));
    }

    @Override
    public AgendaResponseDto update(AgendaRequestDto dto) {
        if (dto.getId() == null) {
            return null;
        }
        if (findById(dto.getId()) == null) {
            return null;
        }

        return this.toDto(repository.save(toEntity(dto)));
    }

    @Override
    public boolean delete(Long id) {
        return false;
    }
}

package cl.duoc.agenda.controller;

import cl.duoc.agenda.dto.AgendaResponseDto;
import cl.duoc.agenda.service.AgendaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/agenda")
@RequiredArgsConstructor
public class AgendaController {

    private final AgendaService service;

    @GetMapping("/{id}")
    public ResponseEntity<AgendaResponseDto> findById(@PathVariable Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<AgendaResponseDto>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/by-doctor/{doctorId}")
    public ResponseEntity<List<AgendaResponseDto>> findByDoctorId(@PathVariable Long doctorId) {
        return ResponseEntity.ok(service.findByDoctorId(doctorId));
    }

    @GetMapping("/by-patient/{patientId}")
    public ResponseEntity<List<AgendaResponseDto>> findByPatientId(@PathVariable Long patientId) {
        return ResponseEntity.ok(service.findByPatientId(patientId));
    }
}

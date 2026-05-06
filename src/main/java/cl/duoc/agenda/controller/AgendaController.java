package cl.duoc.agenda.controller;

import cl.duoc.agenda.dto.AgendaRequestDto;
import cl.duoc.agenda.dto.AgendaResponseDto;
import cl.duoc.agenda.service.AgendaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping
    public ResponseEntity<AgendaResponseDto> create(@Valid @RequestBody AgendaRequestDto dto){
        AgendaResponseDto response = service.create(dto);
        if (response == null) return ResponseEntity.badRequest().build();

        return ResponseEntity.created(null).body(service.create(dto));
    }
}

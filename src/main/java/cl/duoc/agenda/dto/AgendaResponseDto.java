package cl.duoc.agenda.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter @Getter @NoArgsConstructor @AllArgsConstructor
public class AgendaResponseDto {
    @NotNull
    private Long id;
    @NotNull
    private Long patientId;
    @NotNull
    private Long doctorId;

    @NotBlank
    private String date;
}

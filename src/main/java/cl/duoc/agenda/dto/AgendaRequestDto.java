package cl.duoc.agenda.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter @Setter @AllArgsConstructor @NoArgsConstructor
public class AgendaRequestDto {

    private Long id;
    @NotNull
    @Digits(integer = 19, fraction = 0, message = "Debes indicar un númerico")
    @Min(1)
    private Long patientId;
    @NotNull
    @Digits(integer = 19, fraction = 0)
    private Long doctorId;
    @NotBlank
    @Size(min = 10, max = 10)
    private String date;
}

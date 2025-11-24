package org.example.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Respuesta con estadísticas de verificación de ADN")
public class StatsResponse {

    @JsonProperty("count_mutant_dna")
    @Schema(description = "Número de secuencias de ADN mutante encontradas", example = "40")
    private long countMutantDna;

    @JsonProperty("count_human_dna")
    @Schema(description = "Número de secuencias de ADN humano encontradas", example = "100")
    private long countHumanDna;

    @Schema(description = "Proporción de mutantes respecto a la población total", example = "0.4")
    private double ratio;
}

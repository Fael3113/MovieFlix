package dev.rafael.movieflix.controller.response;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

import java.time.LocalDate;
import java.util.List;

@Builder
public record MovieResponse(@Schema(type = "long", description = "Id do filme")
                            Long id,
                            @Schema(type = "string", description = "Titulo do filme")
                            String title,
                            @Schema(type = "string", description = "Descrição do filme")
                            String description,
                            //pattern para o padrão brasileiro de data
                            @Schema(type = "date", description = "Data de lançamento do filme")
                            @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                            LocalDate releaseDate,
                            @Schema(type = "double", description = "Nota do filme")
                            double rating,
                            @Schema(type = "string", description = "Categorias do filme")
                            List<CategoryResponse> categories,
                            @Schema(type = "string", description = "Streamings do filme")
                            List<StreamingResponse> streamings) {
}

package dev.rafael.movieflix.controller.request;

import com.fasterxml.jackson.annotation.JsonFormat;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

import java.time.LocalDate;
import java.util.List;

public record MovieRequest(@Schema(type = "string", description = "Titulo do filme")
                           @NotBlank(message = "Título do filme é obrigatório")
                           String title,
                           @Schema(type = "string", description = "Descrição do filme")
                           String description,
                           //pattern para o padrão brasileiro de data
                           @Schema(type = "date", description = "Data de lançamento do filme")
                           @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy")
                           LocalDate releaseDate,
                           @Schema(type = "double", description = "Nota do filme")
                           double rating,
                           @Schema(type = "long", description = "Id das categorias do filme")
                           List<Long> categories,
                           @Schema(type = "long", description = "Id dos streamings do filme")
                           List<Long> streamings) {
}

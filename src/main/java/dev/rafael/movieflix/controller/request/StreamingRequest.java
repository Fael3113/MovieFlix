package dev.rafael.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record StreamingRequest(@NotBlank(message = "Nome do streaming é obrigatório")
                               @Schema(type = "string", description = "Nome do streaming")
                               String name) {
}

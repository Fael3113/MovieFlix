package dev.rafael.movieflix.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record CategoryRequest (@NotBlank(message = "Nome da categoria é obrigatória")
                               @Schema(type = "string", description = "Nome da categoria")
                               String name) {
}

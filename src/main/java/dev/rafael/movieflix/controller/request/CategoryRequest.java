package dev.rafael.movieflix.controller.request;

import jakarta.validation.constraints.NotBlank;

public record CategoryRequest (@NotBlank(message = "Nome da categoria é obrigatória.")String name) {
}

package dev.rafael.movieflix.controller.request;

import jakarta.validation.constraints.NotBlank;

public record StreamingRequest(@NotBlank(message = "Nome do streaming é obrigatório")
                               String name) {
}

package dev.rafael.movieflix.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record StreamingResponse(@Schema(type = "long", description = "Identificador do streaming")
								Long id,
                                @Schema(type = "string", description = "Nome do streaming")
                                String name) {
}

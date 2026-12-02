package dev.rafael.movieflix.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;

public class OpenApiConfig {

	@Bean
	public OpenAPI apiInfo() {
		return new OpenAPI()
				.info(new Info()
					.title("Movie Flix")
					.description("Api de gerenciamento de catálogo de filmes")
					.version("1.0")
				);
	}
}

package dev.rafael.movieflix.docs;


import dev.rafael.movieflix.controller.request.MovieRequest;
import dev.rafael.movieflix.controller.response.MovieResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Tag(
		name = "Filmes",
		description = "Endpoints responsáveis por listar, buscar, adicionar, alterar e deletar filmes"
)
public interface MovieControllerDoc {

	@Operation(
			summary = "Listar filmes",
			description = "Rota responsável por realizar a busca e retorno de todos os filmes"
	)
	@ApiResponse(responseCode = "200", description = "Todos os filmes encontrados")
	ResponseEntity<List<MovieResponse>> getAll();

	@Operation(
			summary = "Adicionar filme",
			description = "Rota responsável por adicionar novos filmes"
	)
	@ApiResponse(responseCode = "201", description = "Filme adicionado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	ResponseEntity<MovieResponse> save(@RequestBody MovieRequest movieRequest);

	@Operation(
			summary = "Listar o filme por id",
			description = "Essa rota permite encontrar filmes específicos via id"
	)
	@ApiResponse(responseCode = "200", description = "Filme encontrado com sucesso")
	@ApiResponse(responseCode = "404", description = "Filme não encontrado")
	ResponseEntity<MovieResponse> getById(
			@Parameter(description = "Id do filme")
			@PathVariable Long id);

	@Operation(
			summary = "Deletar filme por id",
			description = "Essa rota permite apagar filmes específicos via id"
	)
	@ApiResponse(responseCode = "204", description = "Filme deletado com sucesso")
	ResponseEntity<Void> delete(
			@Parameter(description = "Id do filme")
			@PathVariable Long id);

	@Operation(
			summary = "Atualizar filme por id",
			description = "Essa rota permite atualizar filmes existentes via id"
	)
	@ApiResponse(responseCode = "200", description = "Filme alterado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Filme não encontrado")
	ResponseEntity<MovieResponse> update(
			@Parameter(description = "Id do filme")
			@PathVariable Long id,
			@RequestBody MovieRequest movieRequest);

	@Operation(
			summary = "Buscar filmes por categoria",
			description = "Essa rota permite listar os filmes de uma categoria específica via id da categoria"
	)
	@ApiResponse(responseCode = "200", description = "Filmes da categoria encontrados com sucesso")
	ResponseEntity<List<MovieResponse>> getByCategory(
			@Parameter(description = "Id da categoria")
			@RequestParam Long category);

	@Operation(
			summary = "Buscar filmes por streaming",
			description = "Essa rota permite listar os filmes de um streaming específico via id do streaming"
	)
	@ApiResponse(responseCode = "200", description = "Filmes do streaming encontrados com sucesso")
	ResponseEntity<List<MovieResponse>> getByStreaming(
			@Parameter(description = "Id do streaming")
			@RequestParam Long streaming);

}

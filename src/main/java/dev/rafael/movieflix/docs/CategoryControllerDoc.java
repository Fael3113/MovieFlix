package dev.rafael.movieflix.docs;

import dev.rafael.movieflix.controller.request.CategoryRequest;
import dev.rafael.movieflix.controller.response.CategoryResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Tag(
	name = "Categorias",
	description = "Endpoints responsáveis por listar, adicionar, alterar e deletar categorias"
)
public interface CategoryControllerDoc {

	@Operation(
			summary = "Listar categorias",
			description = "Rota responsável por realizar a busca e retorno das categorias/gêneros"
	)
	@ApiResponse(responseCode = "200", description = "Todas as categorias encontradas")
	ResponseEntity<List<CategoryResponse>> getAll();

	@Operation(
			summary = "Adicionar categoria",
			description = "Rota responsável por adicionar novas categorias/gêneros"
	)
	@ApiResponse(responseCode = "201", description = "Categoria adicionada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	ResponseEntity<CategoryResponse> save(@RequestBody CategoryRequest request);

	@Operation(
			summary = "Listar a categoria por id",
			description = "Essa rota permite encontrar categorias específicas via id"
	)
	@ApiResponse(responseCode = "200", description = "Categoria encontrada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Categoria não encontrada")
	ResponseEntity<CategoryResponse> getById(
			@Parameter(description = "Id da categoria")
			@PathVariable Long id);

	@Operation(
			summary = "Deletar categoria por id",
			description = "Essa rota permite apagar categorias específicas via id"
	)
	@ApiResponse(responseCode = "204", description = "Categoria deletada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Categoria não encontrada")
	ResponseEntity<Void> deleteById(
			@Parameter(description = "Id da categoria")
			@PathVariable Long id);

	@Operation(
			summary = "Atualizar categoria por id",
			description = "Essa rota permite atualizar categorias existentes via id"
	)
	@ApiResponse(responseCode = "200", description = "Categoria alterada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Categoria não encontrada")
	ResponseEntity<CategoryResponse> update(
			@Parameter(description = "Id da categoria")
			@PathVariable Long id,
			@RequestBody CategoryRequest request);

}

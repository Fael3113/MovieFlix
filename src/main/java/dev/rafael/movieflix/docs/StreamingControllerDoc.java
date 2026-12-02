package dev.rafael.movieflix.docs;

import dev.rafael.movieflix.controller.request.StreamingRequest;
import dev.rafael.movieflix.controller.response.StreamingResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@Tag(
	name = "Streamings",
	description = "Endpoints responsáveis por listar, adicionar, alterar e deletar streamings"
)
public interface StreamingControllerDoc {

	@Operation(
			summary = "Listar streamings",
			description = "Rota responsável por realizar a busca e retorno dos streamings"
	)
	@ApiResponse(responseCode = "200", description = "Todos os streamings encontrados")
	ResponseEntity<List<StreamingResponse>> getAll();

	@Operation(
			summary = "Adicionar streaming",
			description = "Rota responsável por adicionar novos streamings"
	)
	@ApiResponse(responseCode = "201", description = "Streaming adicionado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	ResponseEntity<StreamingResponse> save(@RequestBody StreamingRequest request);

	@Operation(
			summary = "Listar o streaming por id",
			description = "Essa rota permite encontrar streamings específicos via id"
	)
	@ApiResponse(responseCode = "200", description = "Streaming encontrado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Streaming não encontrado")
	ResponseEntity<StreamingResponse> getById(
			@Parameter(description = "Id do streaming")
			@PathVariable Long id);

	@Operation(
			summary = "Deletar streaming por id",
			description = "Essa rota permite apagar streamings específicos via id"
	)
	@ApiResponse(responseCode = "204", description = "Streaming deletado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Streaming não encontrada")
	ResponseEntity<Void> deleteById(
			@Parameter(description = "Id do streaming")
			@PathVariable Long id);

	@Operation(
			summary = "Atualizar streaming por id",
			description = "Essa rota permite atualizar streamings existentes via id"
	)
	@ApiResponse(responseCode = "200", description = "Streaming alterado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados inválidos na requisição")
	@ApiResponse(responseCode = "404", description = "Streaming não encontrado")
	ResponseEntity<StreamingResponse> update(
			@Parameter(description = "Id do streaming")
			@PathVariable Long id,
			@RequestBody StreamingRequest request);

}

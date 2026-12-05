package dev.rafael.movieflix.docs;

import dev.rafael.movieflix.controller.request.LoginRequest;
import dev.rafael.movieflix.controller.request.UserRequest;
import dev.rafael.movieflix.controller.response.LoginResponse;
import dev.rafael.movieflix.controller.response.UserResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestBody;

@Tag(
	name = "Auth",
	description = "Endpoints responsáveis por registrar e logar usuários"
)
public interface AuthControllerDoc {

	@Operation(
			summary = "Registrar usuário",
			description = "Rota responsável por realizar o cadastro do usuário"
	)
	@ApiResponse(responseCode = "201", description = "Cadastro criado")
	ResponseEntity<UserResponse> register(@RequestBody UserRequest request);

	@Operation(
			summary = "Logar usuário",
			description = "Rota responsável por logar o usuário cadastrado"
	)
	@ApiResponse(responseCode = "200", description = "Login realizado")
	@ApiResponse(responseCode = "401", description = "Usuário ou senha inválido")
	ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request);

}

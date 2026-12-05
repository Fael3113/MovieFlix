package dev.rafael.movieflix.controller;

import dev.rafael.movieflix.config.TokenService;
import dev.rafael.movieflix.controller.request.LoginRequest;
import dev.rafael.movieflix.controller.request.UserRequest;
import dev.rafael.movieflix.controller.response.LoginResponse;
import dev.rafael.movieflix.controller.response.UserResponse;
import dev.rafael.movieflix.docs.AuthControllerDoc;
import dev.rafael.movieflix.entity.User;
import dev.rafael.movieflix.exceptions.UsernameOrPasswordInvalidException;
import dev.rafael.movieflix.mapper.UserMapper;
import dev.rafael.movieflix.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/flix/auth")
@RequiredArgsConstructor
public class AuthController implements AuthControllerDoc {

	private final UserService userService;
	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;

	@PostMapping("/register")
	public ResponseEntity<UserResponse> register(@RequestBody UserRequest request){
		User savedUser = userService.save(UserMapper.toUser(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toUserResponse(savedUser));
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest request){
		try {
			UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.email(), request.password());
			Authentication authentication = authenticationManager.authenticate(userAndPass);

			User user = (User) authentication.getPrincipal();
			String token = tokenService.generateToken(user);

			return ResponseEntity.ok(new LoginResponse(token));
		} catch (BadCredentialsException e) {
			throw new UsernameOrPasswordInvalidException("Usuário ou senha inválido.");
		}
	}

}

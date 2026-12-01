package dev.rafael.movieflix.controller;

import dev.rafael.movieflix.controller.request.UserRequest;
import dev.rafael.movieflix.controller.response.UserResponse;
import dev.rafael.movieflix.entity.User;
import dev.rafael.movieflix.mapper.UserMapper;
import dev.rafael.movieflix.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

	private UserService userService;

	@PostMapping("/auth/register")
	public ResponseEntity<UserResponse> register(@RequestBody UserRequest request){
		User savedUser = userService.save(UserMapper.toUser(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toUserResponse(savedUser));
	}

}

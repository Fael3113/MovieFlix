package dev.rafael.movieflix.service;

import dev.rafael.movieflix.entity.User;
import dev.rafael.movieflix.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;

	public User save(User user){
		return userRepository.save(user);
	}

}

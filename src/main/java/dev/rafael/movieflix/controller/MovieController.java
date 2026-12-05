package dev.rafael.movieflix.controller;

import dev.rafael.movieflix.controller.request.MovieRequest;
import dev.rafael.movieflix.controller.response.MovieResponse;
import dev.rafael.movieflix.docs.MovieControllerDoc;
import dev.rafael.movieflix.entity.Movie;
import dev.rafael.movieflix.mapper.MovieMapper;
import dev.rafael.movieflix.service.MovieService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flix/movie")
@RequiredArgsConstructor
public class MovieController implements MovieControllerDoc {

	private  final MovieService movieService;

	@GetMapping
	public ResponseEntity<List<MovieResponse>> getAll(){
		List<MovieResponse> movies = movieService.findAll()
				.stream()
				.map(MovieMapper::toMovieResponse)
				.toList();
		return ResponseEntity.ok(movies);
	}

	@PostMapping
	public ResponseEntity<MovieResponse> save(@Valid @RequestBody MovieRequest movieRequest){
		Movie savedMovie = movieService.save(MovieMapper.toMovie(movieRequest));
		return ResponseEntity.status(HttpStatus.CREATED).body(MovieMapper.toMovieResponse(savedMovie));
	}

	@GetMapping("/{id}")
	public ResponseEntity<MovieResponse> getById(@PathVariable Long id){
		return movieService.findById(id)
				.map(movie -> ResponseEntity.ok(MovieMapper.toMovieResponse(movie)))
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id){
		movieService.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<MovieResponse> update(@PathVariable Long id, @Valid @RequestBody MovieRequest movieRequest){
		return movieService.update(id, MovieMapper.toMovie(movieRequest))
				.map(movie -> ResponseEntity.ok(MovieMapper.toMovieResponse(movie)))
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping(value = "/search", params = "category")
	public ResponseEntity<List<MovieResponse>> getByCategory(@RequestParam Long category){
		List<MovieResponse> moviesByCategories  = movieService.findByCategory(category).stream()
				.map(MovieMapper::toMovieResponse)
				.toList();
		return ResponseEntity.ok(moviesByCategories);
	}

	@GetMapping(value = "/search", params = "streaming")
	public ResponseEntity<List<MovieResponse>> getByStreaming(@RequestParam Long streaming){
		List<MovieResponse> movieByStreamings = movieService.findByStreaming(streaming).stream()
				.map(MovieMapper::toMovieResponse)
				.toList();
		return ResponseEntity.ok(movieByStreamings);
	}
}

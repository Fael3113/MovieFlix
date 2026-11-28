package dev.rafael.movieflix.controller;

import dev.rafael.movieflix.controller.request.MovieRequest;
import dev.rafael.movieflix.controller.response.MovieResponse;
import dev.rafael.movieflix.entity.Movie;
import dev.rafael.movieflix.mapper.MovieMapper;
import dev.rafael.movieflix.service.MovieService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flix/movie")
@RequiredArgsConstructor
public class MovieController {

	private  final MovieService movieService;

	@GetMapping
	public ResponseEntity<List<MovieResponse>> getAllMovies(){
		List<MovieResponse> movies = movieService.findAll()
				.stream()
				.map(MovieMapper::toMovieResponse)
				.toList();
		return ResponseEntity.ok(movies);
	}

	@PostMapping
	public ResponseEntity<MovieResponse> saveMovie(@RequestBody MovieRequest movieRequest){
		Movie savedMovie = movieService.saveMovie(MovieMapper.toMovie(movieRequest));
		return ResponseEntity.ok(MovieMapper.toMovieResponse(savedMovie));
	}

	@GetMapping("/{id}")
	public ResponseEntity<MovieResponse> getMovieById(@PathVariable Long id){
		return movieService.findById(id)
				.map(movie -> ResponseEntity.ok(MovieMapper.toMovieResponse(movie)))
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteMovie(@PathVariable Long id){
		movieService.deleteMovie(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<MovieResponse> updateMovie(@PathVariable Long id, @RequestBody MovieRequest movieRequest){
		return movieService.update(id, MovieMapper.toMovie(movieRequest))
				.map(movie -> ResponseEntity.ok(MovieMapper.toMovieResponse(movie)))
				.orElse(ResponseEntity.notFound().build());
	}

	@GetMapping("/search")
	public ResponseEntity<List<MovieResponse>> getByCategory(@RequestParam Long category){
		List<MovieResponse> moviesByCategories  = movieService.findByCategory(category).stream()
				.map(MovieMapper::toMovieResponse)
				.toList();
		return ResponseEntity.ok(moviesByCategories);
	}
}

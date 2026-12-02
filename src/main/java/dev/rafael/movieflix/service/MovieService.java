package dev.rafael.movieflix.service;

import dev.rafael.movieflix.entity.Category;
import dev.rafael.movieflix.entity.Movie;
import dev.rafael.movieflix.entity.Streaming;
import dev.rafael.movieflix.repository.MovieRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MovieService {

	private final MovieRepository movieRepository;
	private final CategoryService categoryService;
	private final StreamingService streamingService;

	public List<Movie> findAll(){
		return movieRepository.findAll();
	}

	public Optional<Movie> findById(Long id) {
		return movieRepository.findById(id);
	}

	public Movie save(Movie movie){
		movie.setCategories(this.findCategories(movie.getCategories()));
		movie.setStreamings(this.findStreamings(movie.getStreamings()));
		return movieRepository.save(movie);
	}

	public void delete(Long id){
		movieRepository.deleteById(id);
	}

	public Optional<Movie> update(Long movieId, Movie updateMovie){
		Optional<Movie> optionalMovie = movieRepository.findById(movieId);
		if (optionalMovie.isPresent()){
			List<Category> categories = this.findCategories(updateMovie.getCategories());
			List<Streaming> streamings = this.findStreamings(updateMovie.getStreamings());

			Movie movie = optionalMovie.get();
			movie.setTitle(updateMovie.getTitle());
			movie.setDescription(updateMovie.getDescription());
			movie.setReleaseDate(updateMovie.getReleaseDate());
			movie.setRating(updateMovie.getRating());

			movie.getCategories().clear();
			movie.getCategories().addAll(categories);
			movie.getStreamings().clear();
			movie.getStreamings().addAll(streamings);

			movieRepository.save(movie);
			return Optional.of(movie);
		}
		return Optional.empty();
	}

	public List<Movie> findByCategory(Long categoryId){
		return movieRepository.findMovieByCategoriesIn(List.of(Category.builder().id(categoryId).build()));
	}

	public List<Movie> findByStreaming(Long streamingId){
		return movieRepository.findMovieByStreamingsIn(List.of(Streaming.builder().id(streamingId).build()));
	}

	private List<Category> findCategories(List<Category> categories){
		List<Category> categoriesFound = new ArrayList<>();
		categories.forEach(category -> {
			categoryService.findById(category.getId()).ifPresent(categoriesFound::add);
		});
		return categoriesFound;
	}

	private List<Streaming> findStreamings(List<Streaming> streamings){
		List<Streaming> streamingsFound = new ArrayList<>();
		streamings.forEach(streaming -> {
			streamingService.findById(streaming.getId()).ifPresent(streamingsFound::add);
		});
		return streamingsFound;
	}
}

package dev.rafael.movieflix.repository;

import dev.rafael.movieflix.entity.Category;
import dev.rafael.movieflix.entity.Movie;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long> {

	List<Movie> findMovieByCategoriesIn(List<Category> categories);
}

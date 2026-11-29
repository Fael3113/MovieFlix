package dev.rafael.movieflix.service;

import dev.rafael.movieflix.entity.Category;
import dev.rafael.movieflix.entity.Streaming;
import dev.rafael.movieflix.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CategoryService {

	private final CategoryRepository categoryRepository;

	public List<Category> findAll() {
		return categoryRepository.findAll();
	}

	public Optional<Category> findById(Long id) {
		return categoryRepository.findById(id);
	}

	public Category save(Category category) {
		return categoryRepository.save(category);
	}

	public void delete(Long id) {
		categoryRepository.deleteById(id);
	}

	public Optional<Category> update(Long categoryId, Category updateCategory) {
		Optional<Category> optionalCategory = categoryRepository.findById(categoryId);
		if (optionalCategory.isPresent()) {
			Category category = optionalCategory.get();
			category.setName(updateCategory.getName());

			categoryRepository.save(category);
			return Optional.of(category);
		}
		return Optional.empty();
	}
}

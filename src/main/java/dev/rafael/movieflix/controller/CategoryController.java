package dev.rafael.movieflix.controller;

import dev.rafael.movieflix.controller.request.CategoryRequest;
import dev.rafael.movieflix.controller.response.CategoryResponse;
import dev.rafael.movieflix.docs.CategoryControllerDoc;
import dev.rafael.movieflix.entity.Category;
import dev.rafael.movieflix.mapper.CategoryMapper;
import dev.rafael.movieflix.service.CategoryService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController()
@RequestMapping("/flix/category")
@RequiredArgsConstructor
public class CategoryController implements CategoryControllerDoc {

	private final CategoryService categoryService;

	@GetMapping()
	public ResponseEntity<List<CategoryResponse>> getAll() {
		List<CategoryResponse> categories = categoryService.findAll()
				.stream()
				.map(CategoryMapper::toCategoryResponse)
				.toList();
		return ResponseEntity.ok(categories);
	}

	@PostMapping()
	public ResponseEntity<CategoryResponse> save(@Valid @RequestBody CategoryRequest request) {
		Category savedCategory = categoryService.save(CategoryMapper.toCategory(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(CategoryMapper.toCategoryResponse(savedCategory));
	}

	@GetMapping("/{id}")
	public ResponseEntity<CategoryResponse> getById(@PathVariable Long id) {
		return categoryService.findById(id)
				.map(category -> ResponseEntity.ok(CategoryMapper.toCategoryResponse(category)))
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		categoryService.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<CategoryResponse> update(@PathVariable Long id, @Valid @RequestBody CategoryRequest request) {
		return categoryService.update(id, CategoryMapper.toCategory(request))
				.map(category -> ResponseEntity.ok(CategoryMapper.toCategoryResponse(category)))
				.orElse(ResponseEntity.notFound().build());
	}
}

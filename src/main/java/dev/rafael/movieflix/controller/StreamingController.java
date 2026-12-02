package dev.rafael.movieflix.controller;

import dev.rafael.movieflix.controller.request.StreamingRequest;
import dev.rafael.movieflix.controller.response.StreamingResponse;
import dev.rafael.movieflix.docs.StreamingControllerDoc;
import dev.rafael.movieflix.entity.Streaming;
import dev.rafael.movieflix.mapper.StreamingMapper;
import dev.rafael.movieflix.service.StreamingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/flix/streaming")
@RequiredArgsConstructor
public class StreamingController implements StreamingControllerDoc {

	private final StreamingService streamingService;

	@GetMapping()
	public ResponseEntity<List<StreamingResponse>> getAll() {
		List<StreamingResponse> streamings = streamingService.findAll()
				.stream()
				.map(StreamingMapper::toStreamingResponse)
				.toList();
		return ResponseEntity.ok(streamings);
	}

	@PostMapping()
	public ResponseEntity<StreamingResponse> save(@Valid @RequestBody StreamingRequest request) {
		Streaming savedStreaming = streamingService.save(StreamingMapper.toStreaming(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(StreamingMapper.toStreamingResponse(savedStreaming));
	}

	@GetMapping("/{id}")
	public ResponseEntity<StreamingResponse> getById(@PathVariable Long id) {
		return streamingService.findById(id)
				.map(streaming -> ResponseEntity.ok(StreamingMapper.toStreamingResponse(streaming)))
				.orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteById(@PathVariable Long id) {
		streamingService.delete(id);
		return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<StreamingResponse> update(@PathVariable Long id, @Valid @RequestBody StreamingRequest request) {
		return streamingService.update(id, StreamingMapper.toStreaming(request))
				.map(streaming -> ResponseEntity.ok(StreamingMapper.toStreamingResponse(streaming)))
				.orElse(ResponseEntity.notFound().build());
	}
}

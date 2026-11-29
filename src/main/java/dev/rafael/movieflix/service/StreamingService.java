package dev.rafael.movieflix.service;

import dev.rafael.movieflix.entity.Streaming;
import dev.rafael.movieflix.repository.StreamingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class StreamingService {

	private final StreamingRepository streamingRepository;

	public List<Streaming> findAll() {
		return streamingRepository.findAll();
	}

	public Optional<Streaming> findById(Long id) {
		return streamingRepository.findById(id);
	}

	public Streaming save(Streaming streaming) {
		return streamingRepository.save(streaming);
	}

	public void delete(Long id) {
		streamingRepository.deleteById(id);
	}

	public Optional<Streaming> update(Long streamingId, Streaming updateStreaming) {
		Optional<Streaming> optionalStreaming = streamingRepository.findById(streamingId);
		if (optionalStreaming.isPresent()) {
			Streaming streaming = optionalStreaming.get();
			streaming.setName(updateStreaming.getName());

			streamingRepository.save(streaming);
			return Optional.of(streaming);
		}
		return Optional.empty();
	}
}

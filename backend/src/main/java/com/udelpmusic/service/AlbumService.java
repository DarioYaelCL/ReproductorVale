package com.udelpmusic.service;

import com.udelpmusic.dto.Dtos.AlbumDto;
import com.udelpmusic.entity.Album;
import com.udelpmusic.exception.Exceptions.ResourceNotFoundException;
import com.udelpmusic.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
    }

    public List<AlbumDto> getAllAlbums() {
        return albumRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<AlbumDto> searchAlbums(String query) {
        return albumRepository.findByTitleContainingIgnoreCase(query)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public AlbumDto getAlbumById(Long id) {
        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Album not found with id: " + id));
        return toDto(album);
    }

    private AlbumDto toDto(Album album) {
        return new AlbumDto(
                album.getId(),
                album.getTitle(),
                album.getCoverUrl(),
                album.getReleaseYear(),
                album.getGenre(),
                album.getArtist().getId(),
                album.getArtist().getName()
        );
    }
}

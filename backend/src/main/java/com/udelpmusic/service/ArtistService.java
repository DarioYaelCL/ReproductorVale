package com.udelpmusic.service;

import com.udelpmusic.dto.Dtos.ArtistDto;
import com.udelpmusic.dto.Dtos.AlbumDto;
import com.udelpmusic.entity.Artist;
import com.udelpmusic.exception.Exceptions.ResourceNotFoundException;
import com.udelpmusic.repository.ArtistRepository;
import com.udelpmusic.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;

    public ArtistService(ArtistRepository artistRepository, AlbumRepository albumRepository) {
        this.artistRepository = artistRepository;
        this.albumRepository = albumRepository;
    }

    public List<ArtistDto> getAllArtists() {
        return artistRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public ArtistDto getArtistById(Long id) {
        Artist artist = artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id: " + id));
        return toDto(artist);
    }

    public List<ArtistDto> searchArtists(String query) {
        return artistRepository.findByNameContainingIgnoreCase(query)
                .stream().map(this::toDto).collect(Collectors.toList());
    }

    public List<AlbumDto> getAlbumsByArtist(Long artistId) {
        return albumRepository.findByArtistId(artistId).stream().map(album -> new AlbumDto(
                album.getId(),
                album.getTitle(),
                album.getCoverUrl(),
                album.getReleaseYear(),
                album.getGenre(),
                album.getArtist().getId(),
                album.getArtist().getName()
        )).collect(Collectors.toList());
    }

    private ArtistDto toDto(Artist artist) {
        return new ArtistDto(
                artist.getId(),
                artist.getName(),
                artist.getBio(),
                artist.getImageUrl()
        );
    }
}

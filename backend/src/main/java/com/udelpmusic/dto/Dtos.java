package com.udelpmusic.dto;

public class Dtos {

    public record SongDto(
        Long id,
        String title,
        Integer durationSeconds,
        Integer trackNumber,
        String filePath,
        String genre,
        Long albumId,
        String albumTitle,
        Long artistId,
        String artistName
    ) {}

    public record AlbumDto(
        Long id,
        String title,
        String coverUrl,
        Integer releaseYear,
        String genre,
        Long artistId,
        String artistName
    ) {}

    public record ArtistDto(
        Long id,
        String name,
        String bio,
        String imageUrl
    ) {}

    public record PlaylistDto(
        Long id,
        String name,
        String description,
        String coverUrl,
        Long userId
    ) {}

    public record GlobalSearchDto(
        java.util.List<ArtistDto> artists,
        java.util.List<AlbumDto> albums,
        java.util.List<SongDto> songs
    ) {}
}

package com.udelpmusic.service;

import com.udelpmusic.dto.Dtos.GlobalSearchDto;
import org.springframework.stereotype.Service;

@Service
public class SearchService {

    private final ArtistService artistService;
    private final AlbumService albumService;
    private final SongService songService;

    public SearchService(ArtistService artistService, AlbumService albumService, SongService songService) {
        this.artistService = artistService;
        this.albumService = albumService;
        this.songService = songService;
    }

    public GlobalSearchDto globalSearch(String query) {
        return new GlobalSearchDto(
            artistService.searchArtists(query),
            albumService.searchAlbums(query),
            songService.searchSongs(query)
        );
    }
}

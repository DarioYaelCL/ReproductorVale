package com.udelpmusic.controller;

import com.udelpmusic.dto.Dtos.ArtistDto;
import com.udelpmusic.dto.Dtos.AlbumDto;
import com.udelpmusic.service.ArtistService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/artists")
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    @GetMapping
    public ResponseEntity<List<ArtistDto>> getAllArtists() {
        return ResponseEntity.ok(artistService.getAllArtists());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ArtistDto> getArtistById(@PathVariable Long id) {
        return ResponseEntity.ok(artistService.getArtistById(id));
    }

    @GetMapping("/{id}/albums")
    public ResponseEntity<List<AlbumDto>> getAlbumsByArtist(@PathVariable Long id) {
        return ResponseEntity.ok(artistService.getAlbumsByArtist(id));
    }
}

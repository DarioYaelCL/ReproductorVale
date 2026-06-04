package com.udelpmusic.controller;

import com.udelpmusic.dto.Dtos.AlbumDto;
import com.udelpmusic.service.AlbumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/albums")
public class AlbumController {

    private final AlbumService albumService;
    private final com.udelpmusic.service.SongService songService;

    public AlbumController(AlbumService albumService, com.udelpmusic.service.SongService songService) {
        this.albumService = albumService;
        this.songService = songService;
    }

    @GetMapping
    public ResponseEntity<List<AlbumDto>> getAllAlbums() {
        return ResponseEntity.ok(albumService.getAllAlbums());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AlbumDto> getAlbumById(@PathVariable Long id) {
        return ResponseEntity.ok(albumService.getAlbumById(id));
    }

    @GetMapping("/{id}/songs")
    public ResponseEntity<List<com.udelpmusic.dto.Dtos.SongDto>> getSongsByAlbum(@PathVariable Long id) {
        return ResponseEntity.ok(songService.getSongsByAlbum(id));
    }
}

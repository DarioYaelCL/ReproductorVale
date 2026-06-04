package com.udelpmusic.controller;

import com.udelpmusic.dto.Dtos.SongDto;
import com.udelpmusic.service.LibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/library")
public class LibraryController {

    private final LibraryService libraryService;

    public LibraryController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<SongDto>> getSavedSongs(@PathVariable Long userId) {
        return ResponseEntity.ok(libraryService.getSavedSongs(userId));
    }

    @PostMapping("/user/{userId}/songs/{songId}")
    public ResponseEntity<Void> addToLibrary(@PathVariable Long userId, @PathVariable Long songId) {
        libraryService.addToLibrary(userId, songId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/user/{userId}/songs/{songId}")
    public ResponseEntity<Void> removeFromLibrary(@PathVariable Long userId, @PathVariable Long songId) {
        libraryService.removeFromLibrary(userId, songId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/user/{userId}/songs/{songId}/saved")
    public ResponseEntity<Boolean> isSaved(@PathVariable Long userId, @PathVariable Long songId) {
        return ResponseEntity.ok(libraryService.isSaved(userId, songId));
    }
}

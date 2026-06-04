package com.udelpmusic.service;

import com.udelpmusic.dto.Dtos.SongDto;
import com.udelpmusic.entity.SavedSong;
import com.udelpmusic.entity.Song;
import com.udelpmusic.entity.User;
import com.udelpmusic.exception.Exceptions.BadRequestException;
import com.udelpmusic.exception.Exceptions.ResourceNotFoundException;
import com.udelpmusic.repository.SavedSongRepository;
import com.udelpmusic.repository.SongRepository;
import com.udelpmusic.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class LibraryService {

    private final SavedSongRepository savedSongRepository;
    private final SongRepository songRepository;
    private final UserRepository userRepository;

    public LibraryService(SavedSongRepository savedSongRepository,
                          SongRepository songRepository,
                          UserRepository userRepository) {
        this.savedSongRepository = savedSongRepository;
        this.songRepository = songRepository;
        this.userRepository = userRepository;
    }

    public List<SongDto> getSavedSongs(Long userId) {
        return savedSongRepository.findByUserId(userId)
                .stream()
                .map(ss -> toDto(ss.getSong()))
                .collect(Collectors.toList());
    }

    public void addToLibrary(Long userId, Long songId) {
        if (savedSongRepository.existsByUserIdAndSongId(userId, songId)) {
            throw new BadRequestException("Song already in library");
        }
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found"));
        savedSongRepository.save(new SavedSong(user, song));
    }

    @Transactional
    public void removeFromLibrary(Long userId, Long songId) {
        savedSongRepository.deleteByUserIdAndSongId(userId, songId);
    }

    public boolean isSaved(Long userId, Long songId) {
        return savedSongRepository.existsByUserIdAndSongId(userId, songId);
    }

    private SongDto toDto(Song song) {
        return new SongDto(
                song.getId(),
                song.getTitle(),
                song.getDurationSeconds(),
                song.getTrackNumber(),
                song.getFilePath(),
                song.getGenre(),
                song.getAlbum() != null ? song.getAlbum().getId() : null,
                song.getAlbum() != null ? song.getAlbum().getTitle() : null,
                song.getArtist().getId(),
                song.getArtist().getName()
        );
    }
}

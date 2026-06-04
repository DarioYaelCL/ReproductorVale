package com.udelpmusic.service;

import com.udelpmusic.dto.Dtos.SongDto;
import com.udelpmusic.entity.PlayHistory;
import com.udelpmusic.entity.Song;
import com.udelpmusic.entity.User;
import com.udelpmusic.exception.Exceptions.ResourceNotFoundException;
import com.udelpmusic.repository.PlayHistoryRepository;
import com.udelpmusic.repository.SongRepository;
import com.udelpmusic.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SongService {

    private final SongRepository songRepository;
    private final UserRepository userRepository;
    private final PlayHistoryRepository playHistoryRepository;

    public SongService(SongRepository songRepository, UserRepository userRepository, PlayHistoryRepository playHistoryRepository) {
        this.songRepository = songRepository;
        this.userRepository = userRepository;
        this.playHistoryRepository = playHistoryRepository;
    }

    public List<SongDto> getAllSongs() {
        return songRepository.findAll().stream().map(this::toDto).collect(Collectors.toList());
    }

    public SongDto getSongById(Long id) {
        Song song = songRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found with id: " + id));
        return toDto(song);
    }

    public List<SongDto> searchSongs(String query) {
        List<Song> songsByTitle = songRepository.findByTitleContainingIgnoreCase(query);
        List<Song> songsByArtist = songRepository.findByArtistNameContainingIgnoreCase(query);
        
        songsByTitle.addAll(songsByArtist);
        return songsByTitle.stream().distinct().map(this::toDto).collect(Collectors.toList());
    }

    public List<SongDto> getSongsByAlbum(Long albumId) {
        return songRepository.findByAlbumId(albumId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public void recordPlayHistory(Long userId, Long songId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found"));

        PlayHistory history = new PlayHistory();
        history.setUser(user);
        history.setSong(song);
        history.setPlayedAt(LocalDateTime.now());
        
        playHistoryRepository.save(history);
    }

    public List<SongDto> getRecentSongs(Long userId) {
        return playHistoryRepository.findTop20ByUserIdOrderByPlayedAtDesc(userId)
                .stream()
                .map(history -> toDto(history.getSong()))
                .distinct()
                .limit(10)
                .collect(Collectors.toList());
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

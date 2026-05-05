package com.udelpmusic.service;

import com.udelpmusic.dto.Dtos.PlaylistDto;
import com.udelpmusic.entity.Playlist;
import com.udelpmusic.entity.Song;
import com.udelpmusic.entity.User;
import com.udelpmusic.exception.Exceptions.ResourceNotFoundException;
import com.udelpmusic.repository.PlaylistRepository;
import com.udelpmusic.repository.SongRepository;
import com.udelpmusic.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final UserRepository userRepository;
    private final SongRepository songRepository;

    public PlaylistService(PlaylistRepository playlistRepository, UserRepository userRepository, SongRepository songRepository) {
        this.playlistRepository = playlistRepository;
        this.userRepository = userRepository;
        this.songRepository = songRepository;
    }

    public List<PlaylistDto> getUserPlaylists(Long userId) {
        return playlistRepository.findByUserId(userId).stream().map(this::toDto).collect(Collectors.toList());
    }

    public PlaylistDto createPlaylist(Long userId, String name, String description) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Playlist playlist = new Playlist();
        playlist.setName(name);
        playlist.setDescription(description);
        playlist.setUser(user);

        return toDto(playlistRepository.save(playlist));
    }

    public void addSongToPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new ResourceNotFoundException("Playlist not found"));
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found"));

        playlist.getSongs().add(song);
        playlistRepository.save(playlist);
    }

    public void removeSongFromPlaylist(Long playlistId, Long songId) {
        Playlist playlist = playlistRepository.findById(playlistId)
                .orElseThrow(() -> new ResourceNotFoundException("Playlist not found"));
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found"));

        playlist.getSongs().remove(song);
        playlistRepository.save(playlist);
    }

    private PlaylistDto toDto(Playlist playlist) {
        return new PlaylistDto(
                playlist.getId(),
                playlist.getName(),
                playlist.getDescription(),
                playlist.getCoverUrl(),
                playlist.getUser().getId()
        );
    }
}

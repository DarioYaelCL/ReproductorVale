package com.udelpmusic.service;

import com.udelpmusic.entity.Song;
import com.udelpmusic.exception.Exceptions.ResourceNotFoundException;
import com.udelpmusic.repository.SongRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;

import java.nio.file.Path;
import java.nio.file.Paths;

@Service
public class StreamService {

    private final SongRepository songRepository;

    @Value("${music.storage.path:./data/music-files}")
    private String musicStoragePath;

    public StreamService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public Resource getAudioStream(Long songId) {
        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new ResourceNotFoundException("Song not found with id: " + songId));

        try {
            Path filePath = Paths.get(musicStoragePath).resolve(song.getFilePath()).normalize();
            Resource resource = new UrlResource(filePath.toUri());

            if (resource.exists() && resource.isReadable()) {
                return resource;
            } else {
                throw new ResourceNotFoundException("Audio file not found or not readable: " + song.getFilePath());
            }
        } catch (Exception ex) {
            throw new ResourceNotFoundException("Error loading audio file: " + ex.getMessage());
        }
    }
}

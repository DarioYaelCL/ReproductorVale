package com.udelpmusic.repository;

import com.udelpmusic.entity.SavedSong;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface SavedSongRepository extends JpaRepository<SavedSong, Long> {
    List<SavedSong> findByUserId(Long userId);
    Optional<SavedSong> findByUserIdAndSongId(Long userId, Long songId);
    boolean existsByUserIdAndSongId(Long userId, Long songId);
    void deleteByUserIdAndSongId(Long userId, Long songId);
}

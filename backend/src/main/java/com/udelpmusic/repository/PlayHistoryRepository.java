package com.udelpmusic.repository;

import com.udelpmusic.entity.PlayHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PlayHistoryRepository extends JpaRepository<PlayHistory, Long> {
    List<PlayHistory> findTop20ByUserIdOrderByPlayedAtDesc(Long userId);
}

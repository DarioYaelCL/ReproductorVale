package com.udelpmusic.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "saved_songs", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"user_id", "song_id"})
})
public class SavedSong {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "song_id", nullable = false)
    private Song song;

    public SavedSong() {}

    public SavedSong(User user, Song song) {
        this.user = user;
        this.song = song;
    }

    public Long getId() { return id; }
    public User getUser() { return user; }
    public Song getSong() { return song; }
}

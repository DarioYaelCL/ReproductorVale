package com.udelpmusic.controller;

import com.udelpmusic.service.StreamService;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stream")
public class StreamController {

    private final StreamService streamService;

    public StreamController(StreamService streamService) {
        this.streamService = streamService;
    }

    @GetMapping("/{songId}")
    public ResponseEntity<Resource> streamAudio(@PathVariable Long songId) {
        Resource audio = streamService.getAudioStream(songId);
        
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType("audio/mpeg"))
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=\"" + audio.getFilename() + "\"")
                .body(audio);
    }
}

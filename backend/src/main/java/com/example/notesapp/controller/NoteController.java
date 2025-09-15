package com.example.notesapp.controller;

import com.example.notesapp.model.Note;
import com.example.notesapp.service.NoteService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/notes")
public class NoteController {
    private final NoteService noteService;
    private final String secret = "secretKey";

    public NoteController(NoteService noteService) {
        this.noteService = noteService;
    }

    private Claims decodeToken(String header) {
        String token = header.replace("Bearer ", "");
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
    }

    @GetMapping
    public List<Note> getNotes(@RequestHeader("Authorization") String header) {
        Claims claims = decodeToken(header);
        return noteService.getNotes((String) claims.get("tenant"));
    }

    @PostMapping
    public ResponseEntity<?> addNote(@RequestHeader("Authorization") String header, @RequestBody Map<String, String> body) {
        Claims claims = decodeToken(header);
        try {
            Note note = noteService.addNote((String) claims.get("tenant"), body.get("text"));
            return ResponseEntity.ok(note);
        } catch (RuntimeException e) {
            return ResponseEntity.status(403).body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteNote(@RequestHeader("Authorization") String header, @PathVariable String id) {
        Claims claims = decodeToken(header);
        noteService.deleteNote((String) claims.get("tenant"), id);
        return ResponseEntity.ok(Map.of("success", true));
    }
}

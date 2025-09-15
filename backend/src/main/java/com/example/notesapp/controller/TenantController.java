package com.example.notesapp.controller;

import com.example.notesapp.service.NoteService;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/tenants")
public class TenantController {
    private final NoteService noteService;
    private final String secret = "secretKey";

    public TenantController(NoteService noteService) {
        this.noteService = noteService;
    }

    private Claims decodeToken(String header) {
        String token = header.replace("Bearer ", "");
        return Jwts.parser().setSigningKey(secret).parseClaimsJws(token).getBody();
    }

    @PostMapping("/{slug}/upgrade")
    public ResponseEntity<?> upgrade(@RequestHeader("Authorization") String header, @PathVariable String slug) {
        Claims claims = decodeToken(header);
        if (!"admin".equals(claims.get("role"))) {
            return ResponseEntity.status(403).body(Map.of("error", "Forbidden"));
        }
        noteService.upgradeTenant(slug);
        return ResponseEntity.ok(Map.of("tenant", slug, "plan", noteService.getPlan(slug)));
    }
}

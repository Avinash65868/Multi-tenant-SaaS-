package com.example.notesapp.service;

import com.example.notesapp.model.Note;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class NoteService {
    private final Map<String, List<Note>> tenantNotes = new ConcurrentHashMap<>();
    private final Map<String, String> tenantPlans = new ConcurrentHashMap<>();

    public NoteService() {
        tenantPlans.put("acme", "free");
        tenantPlans.put("globex", "free");
    }

    public List<Note> getNotes(String tenant) {
        return tenantNotes.getOrDefault(tenant, new ArrayList<>());
    }

    public Optional<Note> getNoteById(String tenant, String id) {
        return getNotes(tenant).stream().filter(n -> n.getId().equals(id)).findFirst();
    }

    public Note addNote(String tenant, String text) {
        if (tenantPlans.get(tenant).equals("free") && getNotes(tenant).size() >= 3) {
            throw new RuntimeException("Free plan limit reached");
        }
        Note note = new Note(UUID.randomUUID().toString(), tenant, text);
        tenantNotes.computeIfAbsent(tenant, t -> new ArrayList<>()).add(note);
        return note;
    }

    public void deleteNote(String tenant, String id) {
        tenantNotes.put(tenant, new ArrayList<>(
                getNotes(tenant).stream().filter(n -> !n.getId().equals(id)).toList()
        ));
    }

    public void upgradeTenant(String tenant) {
        tenantPlans.put(tenant, "pro");
    }

    public String getPlan(String tenant) {
        return tenantPlans.get(tenant);
    }
}

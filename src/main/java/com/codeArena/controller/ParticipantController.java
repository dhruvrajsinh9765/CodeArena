package com.codeArena.controller;

import com.codeArena.entity.Participant;
import com.codeArena.service.ParticipantService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@Validated
public class ParticipantController {

    private final ParticipantService participantService;

    @Autowired
    public ParticipantController(ParticipantService participantService) {
        this.participantService = participantService;
    }

    // POST /api/participants
    @PostMapping("/participants")
    public ResponseEntity<Participant> saveParticipant(@Valid @RequestBody Participant participant) {
        Participant saved = participantService.saveParticipant(participant);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // GET /api/participants
    @GetMapping("/participants")
    public ResponseEntity<List<Participant>> getAllParticipants() {
        return ResponseEntity.ok(participantService.getAllParticipants());
    }

    // GET /api/participants/{id}
    @GetMapping("/participants/{id}")
    public ResponseEntity<Participant> getParticipantById(@PathVariable Long id) {
        Participant participant = participantService.getParticipantById(id);
        if (participant == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(participant);
    }

    // PUT /api/participants/{id}
    @PutMapping("/participants/{id}")
    public ResponseEntity<Participant> updateParticipant(@PathVariable Long id,
                                                         @Valid @RequestBody Participant participant) {
        Participant updated = participantService.updateParticipant(id, participant);
        return ResponseEntity.ok(updated);
    }

    // DELETE /api/participants/{id}
    @DeleteMapping("/participants/{id}")
    public ResponseEntity<String> deleteParticipant(@PathVariable Long id) {
        participantService.deleteParticipant(id);
        return ResponseEntity.ok("Deleted participant with id = " + id);
    }
}
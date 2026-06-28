package com.codeArena.service;

import com.codeArena.entity.Participant;
import java.util.List;

public interface ParticipantService {
    Participant saveParticipant(Participant participant);
    List<Participant> getAllParticipants();
    Participant getParticipantById(Long id);
    Participant updateParticipant(Long id, Participant participant);
    void deleteParticipant(Long id);
}
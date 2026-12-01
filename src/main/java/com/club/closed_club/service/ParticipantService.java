package com.club.closed_club.service;

import com.club.closed_club.dto.ParticipantRequestDto;
import com.club.closed_club.dto.ParticipantResponseDto;
import com.club.closed_club.entity.Participant;
import com.club.closed_club.entity.QrCode;
import com.club.closed_club.exception.ParticipantNotFoundException;
import com.club.closed_club.mapper.ParticipantMapper;
import com.club.closed_club.repository.ParticipantRepository;
import com.club.closed_club.repository.QrCodeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class ParticipantService {

    private final ParticipantRepository participantRepository;
    private final QrCodeRepository qrCodeRepository;
    private final ParticipantMapper participantMapper;


    public ParticipantService(ParticipantRepository participantRepository,
                              QrCodeRepository qrCodeRepository,
                              ParticipantMapper participantMapper) {
        this.participantRepository = participantRepository;
        this.qrCodeRepository = qrCodeRepository;
        this.participantMapper = participantMapper;
    }

    @Transactional
    public ParticipantResponseDto createParticipant(ParticipantRequestDto request) {

        Participant participant = participantMapper.toEntity(request);

        Participant saved = participantRepository.save(participant);

        QrCode qrCode = new QrCode();
        qrCode.setUuid(UUID.randomUUID());
        qrCode.setParticipant(saved);
        qrCode.setUsed(false);
        qrCodeRepository.save(qrCode);

        return participantMapper.toDto(saved);
    }


    public List<ParticipantResponseDto> getAllParticipants() {
        return participantRepository.findAll()
                .stream()
                .map(participantMapper::toDto)
                .toList();
    }

    public ParticipantResponseDto getParticipantById(Long id) {
        Optional<Participant> optionalParticipant = participantRepository.findById(id);
        if (optionalParticipant.isEmpty()) {
            throw new ParticipantNotFoundException("Участник с id " + id + " не найден.");
        }
        return participantMapper.toDto(optionalParticipant.get());
    }

    @Transactional
    public ParticipantResponseDto updateParticipant(Long id, ParticipantRequestDto updated) {
        Optional<Participant> optionalParticipant = participantRepository.findById(id);
        if (optionalParticipant.isEmpty()) {
            throw new ParticipantNotFoundException("Участник с id " + id + " не найден.");
        }

        Participant existing = optionalParticipant.get();

        existing.setFirstName(updated.firstName());
        existing.setLastName(updated.lastName());
        existing.setMiddleName(updated.middleName());
        existing.setAge(updated.age());

        Participant saved = participantRepository.save(existing);
        return participantMapper.toDto(saved);
    }

    @Transactional
    public void deleteParticipant(Long id) {
        Optional<Participant> optionalParticipant = participantRepository.findById(id);
        if (optionalParticipant.isEmpty()) {
            throw new ParticipantNotFoundException("Участник с id " + id + " не найден.");
        }
        participantRepository.deleteById(id);
    }
}

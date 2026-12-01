package com.club.closed_club.mapper;

import com.club.closed_club.dto.ParticipantRequestDto;
import com.club.closed_club.dto.ParticipantResponseDto;
import com.club.closed_club.entity.Participant;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ParticipantMapper {

    Participant toEntity(ParticipantRequestDto request);

    ParticipantResponseDto toDto(Participant participant);
}
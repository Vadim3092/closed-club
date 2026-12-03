package com.club.closed_club.mapper;

import com.club.closed_club.dto.QrCodeRequestDto;
import com.club.closed_club.dto.QrCodeResponseDto;
import com.club.closed_club.entity.Participant;
import com.club.closed_club.entity.QrCode;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;


@Mapper(componentModel = "spring")
public interface QrCodeMapper {


    @Mapping(target = "id", ignore = true)
    @Mapping(target = "uuid", expression = "java(java.util.UUID.randomUUID())")
    @Mapping(target = "used", constant = "false")
    @Mapping(target = "usedAt", ignore = true)
    QrCode toEntity(QrCodeRequestDto request, Participant participant);

    @Mapping(source = "participant.id", target = "participantId")
    QrCodeResponseDto toDto(QrCode qrCode);
}
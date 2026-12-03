package com.club.closed_club.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;

@JsonPropertyOrder({"id", "firstName", "middleName", "lastName", "age"})  // Сделал для красоты вывода
public record ParticipantResponseDto(Long id, String firstName, String middleName, String lastName, Integer age) {
}
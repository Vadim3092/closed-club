package com.club.closed_club.handler;


import com.club.closed_club.exception.*;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AgeRestrictionException.class)
    public ResponseEntity<Map<String, String>> handleAgeRestriction(AgeRestrictionException exception) {
        return ResponseEntity.status(403).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(QrCodeAlreadyUsedException.class)
    public ResponseEntity<Map<String, String>> handleAlreadyUsed(QrCodeAlreadyUsedException exception) {
        return ResponseEntity.status(409).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(QrCodeNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleQrCodeNotFound(QrCodeNotFoundException exception) {
        return ResponseEntity.status(404).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(ParticipantNotFoundException.class)
    public ResponseEntity<Map<String, String>> handleParticipantNotFound(ParticipantNotFoundException exception) {
        return ResponseEntity.status(404).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(ParticipantDataException.class)
    public ResponseEntity<Map<String, String>> handleIllegalArgument(ParticipantDataException exception) {
        return ResponseEntity.status(400).body(Map.of("error", exception.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, List<String>>> handleValidationExceptions(MethodArgumentNotValidException exception) {
        List<String> errors = exception.getBindingResult().getFieldErrors()
                .stream()
                .map(error -> error.getDefaultMessage())
                .toList();
        return ResponseEntity.status(400).body(Map.of("errors", errors));
    }
}
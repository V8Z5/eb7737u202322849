package com.electromove.charging.platform.u202322849.charging.interfaces.rest.errors;

import java.util.Locale;
import java.util.NoSuchElementException;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@RequiredArgsConstructor
public class ChargingErrorHandler {
    private final MessageSource messages;

    @ExceptionHandler({HttpMessageNotReadableException.class, MethodArgumentNotValidException.class})
    public ResponseEntity<ApiError> invalidRequest(Locale locale) {
        return error(400, "request.invalid", locale);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ApiError> invalidValue(IllegalArgumentException ex, Locale locale) {
        String key = ex.getMessage();
        int status = "energy.unitMismatch".equals(key) || "energy.insufficient".equals(key) ? 422 : 400;
        return error(status, key, locale);
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<ApiError> notFound(Locale locale) {
        return error(404, "station.notFound", locale);
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<ApiError> concurrentReservation(Locale locale) {
        return error(409, "station.unavailable", locale);
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<ApiError> invalidState(IllegalStateException ex, Locale locale) {
        if ("station.unavailable".equals(ex.getMessage())) return error(409, "station.unavailable", locale);
        return error(500, "server.error", locale);
    }

    private ResponseEntity<ApiError> error(int status, String key, Locale locale) {
        String fallback = messages.getMessage("request.invalid", null, locale);
        return ResponseEntity.status(status).body(new ApiError(status, messages.getMessage(key, null, fallback, locale)));
    }
}

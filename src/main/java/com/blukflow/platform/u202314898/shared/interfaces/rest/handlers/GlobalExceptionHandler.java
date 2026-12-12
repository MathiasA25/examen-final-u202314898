package com.blukflow.platform.u202314898.shared.interfaces.rest.handlers;

import com.blukflow.platform.u202314898.shared.interfaces.rest.resourcese.MessageResource;
import lombok.RequiredArgsConstructor;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.stream.Collectors;

/**
 * Centralized REST exception handler translating validation, domain, and optimistic locking errors
 * into localized HTTP responses based on {@code Accept-Language}.
 *
 * @author Mathias Joaquin Acuache Lucas
 */
@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalExceptionHandler {

    private final MessageSource messageSource;

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<MessageResource> handleIllegalArgumentException(IllegalArgumentException ex) {
        return buildResponse(400, resolveMessage(ex.getMessage()));
    }

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<MessageResource> handleNoSuchElementException(NoSuchElementException ex) {
        return buildResponse(404, resolveMessage(ex.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<MessageResource> handleIllegalStateException(IllegalStateException ex) {
        return buildResponse(409, resolveMessage(ex.getMessage()));
    }

    @ExceptionHandler(OptimisticLockingFailureException.class)
    public ResponseEntity<MessageResource> handleOptimisticLocking(OptimisticLockingFailureException ex) {
        return buildResponse(409, resolveMessage("error.concurrency.conflict"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<MessageResource> handleValidationException(MethodArgumentNotValidException ex) {
        String details = ex.getBindingResult().getFieldErrors().stream()
                .map(error -> error.getDefaultMessage() != null
                        ? resolveMessage(error.getDefaultMessage())
                        : error.getField())
                .distinct()
                .collect(Collectors.joining(" "));
        String message = details.isBlank() ? resolveMessage("error.validation.failed") : details;
        return buildResponse(400, message);
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<MessageResource> handleUnreadableMessage(HttpMessageNotReadableException ex) {
        return buildResponse(400, resolveMessage("error.validation.failed"));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<MessageResource> handleGenericException(Exception ex) {
        return buildResponse(500, resolveMessage("error.internal.server"));
    }

    /**
     * Resolves an i18n message key using the current request locale.
     *
     * @param key the message key from {@code messages*.properties}
     * @return the localized text
     */
    public String resolveMessage(String key) {
        if (key == null || key.isBlank()) {
            return resolveMessage("error.internal.server");
        }
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage(key, null, key, locale);
    }

    private ResponseEntity<MessageResource> buildResponse(int status, String message) {
        return ResponseEntity.status(status).body(new MessageResource(status, message));
    }
}

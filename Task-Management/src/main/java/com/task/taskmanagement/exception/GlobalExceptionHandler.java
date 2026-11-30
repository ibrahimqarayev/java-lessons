package com.task.taskmanagement.exception;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(TaskNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleTaskNotFoundException(TaskNotFoundException ex, HttpServletRequest req) {
        log.warn("Task not found path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), ex.getMessage(), 404);
    }

    @ExceptionHandler(TaskAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleTaskAlreadyExistsException(TaskAlreadyExistsException ex, HttpServletRequest req) {
        log.warn("Task already exists path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), ex.getMessage(), 409);
    }

    @ExceptionHandler(TaskAlreadyDeletedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleTaskAlreadyDeletedException(TaskAlreadyDeletedException ex, HttpServletRequest req) {
        log.warn("Task already deleted path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), ex.getMessage(), 409);
    }

    @ExceptionHandler(UserNotFoundException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public Map<String, Object> handleUserNotFoundException(UserNotFoundException ex, HttpServletRequest req) {
        log.warn("User not found path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), ex.getMessage(), 404);
    }

    @ExceptionHandler(UserAlreadyExistsException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleUserAlreadyExistsException(UserAlreadyExistsException ex, HttpServletRequest req) {
        log.warn("User already exists path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), ex.getMessage(), 409);
    }

    @ExceptionHandler(UserAlreadyDeletedException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleUserAlreadyDeletedException(UserAlreadyDeletedException ex, HttpServletRequest req) {
        log.warn("User already deleted path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), ex.getMessage(), 409);
    }

    @ExceptionHandler(DataIntegrityViolationException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public Map<String, Object> handleDataIntegrityViolationException(DataIntegrityViolationException ex, HttpServletRequest req) {
        log.warn("Data integrity violation path={}, message={}", req.getRequestURI(), ex.getMessage());
        return buildErrorResponse(req.getRequestURI(), "Data integrity violation", 409);
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleMethodArgumentTypeMismatchException(MethodArgumentTypeMismatchException ex, HttpServletRequest req) {
        log.warn("Invalid parameter path={}, param={}, value={}", req.getRequestURI(), ex.getName(), ex.getValue());
        return buildErrorResponse(req.getRequestURI(), "Invalid value for parameter: " + ex.getName(), 400);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, Object> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex, HttpServletRequest req) {
        Map<String, Object> errors = new LinkedHashMap<>();

        ex.getBindingResult().getFieldErrors()
                .forEach(error -> errors.putIfAbsent(
                        error.getField(),
                        error.getDefaultMessage()
                ));

        log.warn("Validation failed path={}, errors={}", req.getRequestURI(), errors);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("path", req.getRequestURI());
        response.put("message", "Validation error");
        response.put("status", 400);
        response.put("errors", errors);
        response.put("timestamp", LocalDateTime.now());

        return response;
    }

    @ExceptionHandler(Exception.class)
    @ResponseStatus(HttpStatus.INTERNAL_SERVER_ERROR)
    public Map<String, Object> handleUnexpected(Exception ex, HttpServletRequest req) {
        log.error("Unexpected error path={}", req.getRequestURI(), ex);
        return buildErrorResponse(req.getRequestURI(), "An unexpected error occurred", 500);
    }

    private Map<String, Object> buildErrorResponse(String path, String message, int status) {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("path", path);
        response.put("message", message);
        response.put("status", status);
        response.put("timestamp", LocalDateTime.now());
        return response;
    }
}
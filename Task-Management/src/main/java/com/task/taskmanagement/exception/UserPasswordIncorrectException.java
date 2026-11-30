package com.task.taskmanagement.exception;

public class UserPasswordIncorrectException extends RuntimeException{
    public UserPasswordIncorrectException(String message) {
        super(message);
    }
}

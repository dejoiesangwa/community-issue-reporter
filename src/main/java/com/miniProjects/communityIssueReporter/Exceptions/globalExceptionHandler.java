package com.miniProjects.communityIssueReporter.Exceptions;

import com.miniProjects.communityIssueReporter.Entities.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;

@RestControllerAdvice
public class globalExceptionHandler {
    @ExceptionHandler(UserAlreadyExists.class)
    public ResponseEntity<String> handlerUserAlreadyExists(UserAlreadyExists e){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(e.getMessage());
    }
    @ExceptionHandler(invalidCredentials.class)
    public ResponseEntity<String> handlerInvalidCredentials(invalidCredentials ex){
       return ResponseEntity
               .status(HttpStatus.UNAUTHORIZED)
               .body(ex.getMessage());
    }
    @ExceptionHandler(categoryDoesntExists.class)
    public ResponseEntity<String> handlerInvalidCredentials(categoryDoesntExists ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
    @ExceptionHandler(categoryAlreadyExists.class)
    public ResponseEntity<String> handlerInvalidCredentials(categoryAlreadyExists ex){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ex.getMessage());
    }
    @ExceptionHandler(issueNotFound.class)
    public ResponseEntity<String> handlerIssueNotFound(issueNotFound ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
    @ExceptionHandler(categoryAlreadyInUse.class)
    public ResponseEntity<String> handlerCategoryAlreadyInUse(categoryAlreadyInUse ex){
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ex.getMessage());
    }
    @ExceptionHandler(NotAssignedToIssue.class)
    public ResponseEntity<String> handlerNotAssignedToIssue(NotAssignedToIssue ex){
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(ex.getMessage());
    }
    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<String> handlerUserNotFound(UserNotFound ex){
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(ex.getMessage());
    }
    @ExceptionHandler(InvalidAssignment.class)
    public ResponseEntity<String> handleInvalidAssignment(
            InvalidAssignment ex
    ) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(ex.getMessage());
    }
    @ExceptionHandler(InvalidIssueState.class)
    public ResponseEntity<String> handleInvalidIssueState(
            InvalidIssueState ex
    ) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(ex.getMessage());
    }
    @ExceptionHandler(AccessDeniedException.class)
    public ResponseEntity<String> handleAccessDenied(
            AccessDeniedException ex
    ) {
        return ResponseEntity
                .status(HttpStatus.FORBIDDEN)
                .body(ex.getMessage());
    }
}

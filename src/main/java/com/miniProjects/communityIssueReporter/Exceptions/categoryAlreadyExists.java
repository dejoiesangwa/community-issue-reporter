package com.miniProjects.communityIssueReporter.Exceptions;

public class categoryAlreadyExists extends RuntimeException {
    public categoryAlreadyExists(String message) {
        super(message);
    }
}

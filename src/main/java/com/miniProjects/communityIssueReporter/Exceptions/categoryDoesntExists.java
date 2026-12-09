package com.miniProjects.communityIssueReporter.Exceptions;

public class categoryDoesntExists extends RuntimeException {
    public categoryDoesntExists(String message) {
        super(message);
    }
}

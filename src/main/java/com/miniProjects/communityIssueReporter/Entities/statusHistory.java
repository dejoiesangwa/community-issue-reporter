package com.miniProjects.communityIssueReporter.Entities;

import com.miniProjects.communityIssueReporter.enums.issueStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name= "status_history")
public class statusHistory {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    private long id;
    @ManyToOne(optional = false)
    @JoinColumn(name="issue_id")
    private issue issue;
    @Enumerated(EnumType.STRING)
    @Column(name="old_status")
    private issueStatus oldStatus;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,name = "new_status")
    private issueStatus newStatus;
    @ManyToOne(optional = false)
    @JoinColumn(name= "user_id")
    private User changedBy;
    @Column(name = "date_updated", nullable = false, updatable = false)
    private LocalDateTime dateUpdated;
    private String resolution;

    public statusHistory() {
    }

    public statusHistory(issue issue, issueStatus oldStatus, issueStatus newStatus, User changedBy, LocalDateTime dateUpdated, String resolution) {
        this.issue = issue;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
        this.changedBy = changedBy;
        this.dateUpdated = dateUpdated;
        this.resolution = resolution;
    }

    public long getId() {
        return id;
    }

    public issue getIssue() {
        return issue;
    }

    public void setIssue(issue issue) {
        this.issue = issue;
    }

    public issueStatus getOldStatus() {
        return oldStatus;
    }

    public void setOldStatus(issueStatus oldStatus) {
        this.oldStatus = oldStatus;
    }

    public issueStatus getNewStatus() {
        return newStatus;
    }

    public void setNewStatus(issueStatus newStatus) {
        this.newStatus = newStatus;
    }

    public User getChangedBy() {
        return changedBy;
    }

    public void setChangedBy(User changedBy) {
        this.changedBy = changedBy;
    }

    public LocalDateTime getDateUpdated() {
        return dateUpdated;
    }

    public void setDateUpdated(LocalDateTime dateUpdated) {
        this.dateUpdated = dateUpdated;
    }

    public String getResolution() {
        return resolution;
    }

    public void setResolution(String resolution) {
        this.resolution = resolution;
    }
}

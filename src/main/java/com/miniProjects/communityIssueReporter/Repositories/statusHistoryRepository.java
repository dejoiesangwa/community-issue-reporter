package com.miniProjects.communityIssueReporter.Repositories;

import com.miniProjects.communityIssueReporter.Entities.statusHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface statusHistoryRepository extends JpaRepository<statusHistory,Long> {
    List<statusHistory> findByIssue_IdOrderByDateUpdatedAscIdAsc(long issueId);

    boolean existsByIssue_IdAndResolutionIsNotNull(long issueId);

    void deleteByIssue_Id(long issueId);
}

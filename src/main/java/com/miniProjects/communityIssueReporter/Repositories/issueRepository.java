package com.miniProjects.communityIssueReporter.Repositories;

import com.miniProjects.communityIssueReporter.Entities.issue;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface issueRepository extends JpaRepository<issue, Long> {
     boolean existsByCategory_Id(long id);
     @Query("SELECT i FROM issue i WHERE i.User.email = :email")
     List<issue> findMyIssuesByEmail(@Param("email") String email);
     @Query("SELECT i FROM issue i WHERE i.staff.email = :email")
     List<issue> findAssignedIssuesByStaffEmail(@Param("email") String email);
}

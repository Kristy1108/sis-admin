package sis.admin.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import sis.admin.Entity.KnownIssue;

import java.util.List;

public interface KnownIssueRepo extends JpaRepository<KnownIssue,Integer> {

    List<KnownIssue> findByIssueMarkStatus(String issueMarkStatus);

    List<KnownIssue> findByIssueMarkStatusAndIssueTeacherNot(String issueMarkStatus, String issueTeacher);

}

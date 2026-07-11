package com.infobyte.library.repository;

import com.infobyte.library.model.IssueRecord;
import com.infobyte.library.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface IssueRecordRepository extends JpaRepository<IssueRecord, Long> {
    List<IssueRecord> findByUser(User user);
    List<IssueRecord> findByStatus(String status);
}

package com.infobyte.library.repository;

import com.infobyte.library.model.Query;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface QueryRepository extends JpaRepository<Query, Long> {
    List<Query> findByStatus(String status);
}

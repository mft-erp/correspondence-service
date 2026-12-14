package com.mftplus.correspondence.repository;


import com.mftplus.correspondence.model.LetterHistory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LetterHistoryRepository extends JpaRepository<LetterHistory, UUID> {
    Page<LetterHistory> findAllByActive(
            boolean active,
            Pageable pageable
    );
}

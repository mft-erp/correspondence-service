package com.mftplus.correspondence.repository;


import com.mftplus.correspondence.model.LetterHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface LetterHistoryRepository extends JpaRepository<LetterHistory, UUID> {

}

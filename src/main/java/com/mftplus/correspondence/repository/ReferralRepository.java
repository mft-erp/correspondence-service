package com.mftplus.correspondence.repository;

import com.mftplus.correspondence.model.Referral;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface ReferralRepository extends JpaRepository<Referral, UUID> {
    Page<Referral> findAllByActive(
            boolean active,
            Pageable pageable
    );
}

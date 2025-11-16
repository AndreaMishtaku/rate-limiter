package com.web.ratelimiter.repository;

import com.web.ratelimiter.model.Claim;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClaimRepository extends JpaRepository<Claim, Long> {
}

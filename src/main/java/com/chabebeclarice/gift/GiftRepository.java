package com.chabebeclarice.gift;

import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;

public interface GiftRepository extends JpaRepository<Gift, Long> {
	@Lock(LockModeType.PESSIMISTIC_WRITE)
	@Query("select gift from Gift gift where gift.id = :id")
	java.util.Optional<Gift> findByIdForUpdate(Long id);
}
package com.manam.leave_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manam.leave_management.entity.TblRequest;

@Repository
public interface TblRequestLeaveRepository extends JpaRepository<TblRequest, Long> {
 Optional<TblRequest> findById(Long id);
}

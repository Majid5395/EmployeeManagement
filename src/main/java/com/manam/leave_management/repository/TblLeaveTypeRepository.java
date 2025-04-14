package com.manam.leave_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import com.manam.leave_management.entity.TblLeaveType;
import com.manam.leave_management.entity.TblUser;

public interface TblLeaveTypeRepository extends JpaRepository<TblLeaveType, Long> {

	Optional<TblLeaveType> findByName(String name);

}

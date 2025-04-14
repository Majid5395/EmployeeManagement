package com.manam.leave_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.manam.leave_management.entity.TblBalances;
import com.manam.leave_management.entity.TblLeaveType;
import com.manam.leave_management.entity.TblUser;

public interface TblLeaveBalanceRepository extends JpaRepository<TblBalances, Long> {

	@Query("select b from TblBalances b where b.user.id = :userId and b.leaveType.id = :leaveTypeId")
	TblBalances findByUserIdAndLeaveTypeId(@Param("userId") Long userId, @Param("leaveTypeId") Long leaveTypeId);

}

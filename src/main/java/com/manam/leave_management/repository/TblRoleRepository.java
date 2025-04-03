package com.manam.leave_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manam.leave_management.entity.TblRole;
import com.manam.leave_management.enums.RoleName;

@Repository
public interface TblRoleRepository extends JpaRepository<TblRole, Long>{
	
	Optional<TblRole> findByRoleName(RoleName roleName);
}

package com.manam.leave_management.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manam.leave_management.entity.TblHoliday;
import com.manam.leave_management.entity.TblSettings;

@Repository
public interface TblSettingRepository extends JpaRepository<TblSettings, Long> {
	Optional<TblSettings> findById(Long id);

}

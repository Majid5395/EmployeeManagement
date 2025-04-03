package com.manam.leave_management.repository;

import java.util.Date;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manam.leave_management.entity.TblHoliday;
@Repository
public interface TblHolidayRepository extends JpaRepository<TblHoliday, Long>{
	
	 Optional<TblHoliday> findByHolidayName(String holidayName);
	 
	 Optional<TblHoliday> findByHolidayDate(Date holidayDate);
	 Optional<TblHoliday> findById(Long id);
}

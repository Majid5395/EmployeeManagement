package com.manam.leave_management.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.manam.leave_management.beans.TblHolidayBean;
import com.manam.leave_management.entity.TblHoliday;
import com.manam.leave_management.repository.TblHolidayRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TblHolidayService {
	
	@Autowired
	TblHolidayRepository tblHolidayRepository;

	public TblHolidayBean addHoliday(TblHolidayBean holidayBean) {
		
		TblHoliday holiday = new TblHoliday();
		holiday.setHolidayName(holidayBean.getHolidayName());
		holiday.setHolidayDate(holidayBean.getHolidayDate());
		holiday.setCreatedBy(holidayBean.getCreatedBy());
		holiday.setLastUpdatedOn(new Date());
		tblHolidayRepository.save(holiday);
		holidayBean.setId(holiday.getId());
			
		return holidayBean;
	}

	public TblHolidayBean updateHoliday(Long id, TblHolidayBean holidayBean) {
		
		Optional<TblHoliday> optionalHoliday =tblHolidayRepository.findById(id);
		// checking the holiday is present or not 
		if(!optionalHoliday.isPresent()) {
			throw new EntityNotFoundException("Holiday not found for ID: " + id);
		}
		// Update existing user details
		TblHoliday holiday = optionalHoliday.get(); 
		holiday.setHolidayName(holidayBean.getHolidayName());
		holiday.setHolidayDate(holidayBean.getHolidayDate());
		holiday.setCreatedBy(holidayBean.getCreatedBy());
		holiday.setLastUpdatedOn(new Date());
		tblHolidayRepository.save(holiday);
		holidayBean.setId(holiday.getId());
		
		
		return holidayBean;
	}

	public TblHolidayBean getHolidayById(Long id) {
		Optional<TblHoliday> Optionalholiday =tblHolidayRepository.findById(id);
		// create a bean because return type is bean
		TblHolidayBean bean = new TblHolidayBean();
		if(!Optionalholiday.isPresent()) {
			throw new EntityNotFoundException("Holiday is not found with this id: "+ id);
			
		}
		else {
			TblHoliday holiday = Optionalholiday.get();
			bean.setHolidayName(holiday.getHolidayName());
			bean.setHolidayDate(holiday.getHolidayDate());
			bean.setId(holiday.getId());
			bean.setCreatedBy(holiday.getCreatedBy());
			bean.setLastUpdatedOn(holiday.getLastUpdatedOn());
		}
		
		return bean;
	}

	public List<TblHolidayBean> getAllHolidays() {
		// create list because return type is listOfBean
		List<TblHolidayBean> list = new ArrayList<TblHolidayBean>();
		
		// take from repo and save into holidayList
		List<TblHoliday> holidayList = tblHolidayRepository.findAll();
		
		// Iterate one by one using for each loop
		for(TblHoliday holiday: holidayList) {
			TblHolidayBean bean = new TblHolidayBean();
			bean.setHolidayName(holiday.getHolidayName());
			bean.setHolidayDate(holiday.getHolidayDate());
			bean.setCreatedBy(holiday.getCreatedBy());
			bean.setId(holiday.getId());
			bean.setLastUpdatedOn(holiday.getLastUpdatedOn());
			
			// add bean into the list
			list.add(bean);
		}
		
		return list;
	}

	public ResponseEntity<Map<String, Object>> deleteHoliday(Long id) {
	Optional<TblHoliday> optionalHoliday = tblHolidayRepository.findById(id);
	
	if(!optionalHoliday.isPresent()) {
		throw new EntityNotFoundException("Holiday not found with this Id: "+id);
		
	}
	TblHoliday holiday= optionalHoliday.get();
	tblHolidayRepository.deleteById(holiday.getId());
		
	   Map<String, Object> response = new HashMap<>();
       response.put("status", "success");
       response.put("message", "User deleted successfully");
       response.put("UserId", id);

       return ResponseEntity.ok(response);
	}
	

}

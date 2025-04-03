package com.manam.leave_management.controllers;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.manam.leave_management.beans.TblHolidayBean;
import com.manam.leave_management.beans.TblUserBean;
import com.manam.leave_management.service.TblHolidayService;



@RestController
@RequestMapping("/holiday")
public class TblHolidayController {
	
	@Autowired
	TblHolidayService holidayService;
	
	    @PostMapping("/addHoliday")
	    public ResponseEntity<TblHolidayBean> addHoliday(@RequestBody TblHolidayBean holidayBean) {
	    	System.out.println("Inside user controller");
	    	TblHolidayBean holidayAdded = holidayService.addHoliday(holidayBean);
	        return ResponseEntity.status(HttpStatus.CREATED).body(holidayAdded);
	    }
	
	    @PutMapping("/updateHoliday/{id}")
	    public ResponseEntity<TblHolidayBean> updateHoliday(@PathVariable("id") Long id, @RequestBody TblHolidayBean holidayBean) {
		   TblHolidayBean updated = holidayService.updateHoliday(id, holidayBean);
	        return ResponseEntity.ok(updated);
	    }
	
	   @GetMapping("/getHolidayById/{id}")
	   public ResponseEntity<TblHolidayBean> getHolidayById(@PathVariable("id") Long id) {
		   TblHolidayBean holiday = holidayService.getHolidayById(id);
	       return ResponseEntity.ok(holiday);
	   }

	   @GetMapping("/getAllHoliday")
	   public ResponseEntity<List<TblHolidayBean>> getAllHoliday() {
	     return ResponseEntity.ok(holidayService.getAllHolidays());
	   }
	   
	   @DeleteMapping("/deleteHoliday/{id}")
	   public ResponseEntity<Map<String, Object>> deleteHoliday(@PathVariable("id") Long id) {
	       return holidayService.deleteHoliday(id);
	   }
	  


}

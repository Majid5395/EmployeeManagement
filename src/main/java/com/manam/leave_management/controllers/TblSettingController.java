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
import com.manam.leave_management.beans.TblSettingBean;
import com.manam.leave_management.service.TblSettingService;

@RestController
@RequestMapping("/setting")
public class TblSettingController {
	
  @Autowired
  TblSettingService tblSettingService;
  
  @PostMapping("/addSetting")
  public ResponseEntity<TblSettingBean> addSetting(@RequestBody TblSettingBean settingBean) {
  	System.out.println("Inside user controller");
  	TblSettingBean settingAdded = tblSettingService.addSetting(settingBean);
      return ResponseEntity.status(HttpStatus.CREATED).body(settingAdded);
  }
  
  @GetMapping("/getAllSetting")
  public ResponseEntity<List<TblSettingBean>> getAllSetting() {
	  return ResponseEntity.ok(tblSettingService.getAllSettings());
  }
  
  @PutMapping("/updateSetting/{id}")
  public ResponseEntity<TblSettingBean> updateSetting(@PathVariable("id") Long id, @RequestBody TblSettingBean settingBean) {
	  TblSettingBean updatedSetting = tblSettingService.updateSettings(id, settingBean);
      return ResponseEntity.ok(updatedSetting);
  }
  
  @DeleteMapping("/deleteSetting/{id}")
  public ResponseEntity<Map<String, Object>> deleteSetting(@PathVariable("id") Long id) {
      return tblSettingService.deleteSetting(id);
  }
 
}

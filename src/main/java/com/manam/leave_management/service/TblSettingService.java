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

import com.manam.leave_management.beans.TblSettingBean;
import com.manam.leave_management.entity.TblSettings;
import com.manam.leave_management.repository.TblSettingRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TblSettingService {
	@Autowired
	TblSettingRepository tblSettingRepository;

	public TblSettingBean addSetting(TblSettingBean settingBean) {
		
		TblSettings setting = new TblSettings();
		setting.setSettingsName(settingBean.getSettingsName());
		setting.setValue(settingBean.getValue());
		setting.setLastUpdatedOn(new Date());
		tblSettingRepository.save(setting);
		
		settingBean.setId(setting.getId());
		
		return settingBean;
	}

	public List<TblSettingBean> getAllSettings() {
		
		// create bean because return type is bean
		List<TblSettingBean> list = new ArrayList<TblSettingBean>();
		
		// take by using repo and put into the SettingList
		List<TblSettings> settingList= tblSettingRepository.findAll();
		
		// Iterate one by one for settingList
		for(TblSettings settings : settingList) {
			TblSettingBean bean= new TblSettingBean();
			bean.setSettingsName(settings.getSettingsName());
			bean.setValue(settings.getValue());
			bean.setLastUpdatedOn(settings.getLastUpdatedOn());
			bean.setId(settings.getId());
			
			// add to the list of bean
			list.add(bean);
		}
		return list;
	}

	public TblSettingBean updateSettings(Long id, TblSettingBean settingBean) {
		// using the repo findbyid by passing id and put into optionalSetting
		  Optional<TblSettings> optionalSetting = tblSettingRepository.findById(id);
		// checking the holiday is present or not 
		  if(!optionalSetting.isPresent()) {
			  throw new EntityNotFoundException("Setting is not found with this Id: "+ id);
		  }
		  
		// Update existing setting details
		  TblSettings settings= optionalSetting.get();
		  settings.setSettingsName(settingBean.getSettingsName());
		  settings.setValue(settingBean.getValue());
		  settings.setLastUpdatedOn(settingBean.getLastUpdatedOn());
		  tblSettingRepository.save(settings);
		  settingBean.setId(settings.getId());
		  
		  
		return settingBean;
	}

	public ResponseEntity<Map<String, Object>> deleteSetting(Long id) {
	     Optional<TblSettings> optionalSetting = tblSettingRepository.findById(id);
	     
	     if(!optionalSetting.isPresent()) {
	    	 throw new EntityNotFoundException("Setting is not found with this id: "+id);
	     }
	     TblSettings settings = optionalSetting.get();
	     tblSettingRepository.findById(settings.getId());
	     
	   Map<String,Object> response= new HashMap<String, Object>();
	   response.put("status", "success");
	   response.put("message", "Setting deleted successfully");
	   response.put("id", id);
	  System.out.println(response+"deleted");
	     
		return ResponseEntity.ok(response);
	}
}

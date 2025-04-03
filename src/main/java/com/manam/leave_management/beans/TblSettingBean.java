package com.manam.leave_management.beans;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class TblSettingBean {
	
	private Long id;
	private String settingsName;
	private String value;
	private Date lastUpdatedOn;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public String getSettingsName() {
		return settingsName;
	}
	public void setSettingsName(String settingsName) {
		this.settingsName = settingsName;
	}
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	@Override
	public String toString() {
		return "TblSettingBean [id=" + id + ", settingsName=" + settingsName + ", value=" + value + ", lastUpdatedOn="
				+ lastUpdatedOn + "]";
	}

}

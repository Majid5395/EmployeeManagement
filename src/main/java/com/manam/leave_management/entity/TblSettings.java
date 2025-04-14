package com.manam.leave_management.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name= "tbl_settings")

public class TblSettings {
	@Id
	@GeneratedValue(generator = "tbl_settings_seq")
	@SequenceGenerator(name = "tbl_settings_seq", sequenceName = "tbl_settings_seq", allocationSize = 1, initialValue=5000)
	private Long id;
	private String settingsName;
	private String value;
	private Date lastUpdatedOn;
	
	@Column(name= "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(name= "id", unique = true, nullable = false)
	public String getSettingsName() {
		return settingsName;
	}
	public void setSettingsName(String settingsName) {
		this.settingsName = settingsName;
	}
	@Column(name= "value", nullable= false)
	public String getValue() {
		return value;
	}
	public void setValue(String value) {
		this.value = value;
	}
	@Column(name = "last_updated_on", nullable = false, length= 23)
	@Temporal(TemporalType.TIMESTAMP)
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	@Override
	public String toString() {
		return "TblSettings [id=" + id + ", settingsName=" + settingsName + ", value=" + value + ", lastUpdatedOn="
				+ lastUpdatedOn + "]";
	}
	
	

}

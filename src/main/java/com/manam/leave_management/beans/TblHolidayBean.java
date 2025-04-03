package com.manam.leave_management.beans;

import java.util.Date;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class TblHolidayBean {
	
	private Long id;
	private Date holidayDate;
	private String holidayName;
	private Long createdBy;
	private Date lastUpdatedOn;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public Date getHolidayDate() {
		return holidayDate;
	}
	public void setHolidayDate(Date holidayDate) {
		this.holidayDate = holidayDate;
	}
	public String getHolidayName() {
		return holidayName;
	}
	public void setHolidayName(String holidayName) {
		this.holidayName = holidayName;
	}
	public Long getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
	}
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	@Override
	public String toString() {
		return "TblHolidayBean [id=" + id + ", holidayDate=" + holidayDate + ", holidayName=" + holidayName
				+ ", createdBy=" + createdBy + ", lastUpdatedOn=" + lastUpdatedOn + "]";
	}
	
}

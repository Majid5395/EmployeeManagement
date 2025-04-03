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
@Table(name= "tbl_holiday")
public class TblHoliday {
	@Id
	@GeneratedValue(generator = "tbl_holiday__seq")
	@SequenceGenerator(name = "tbl_holiday__seq", sequenceName = "tbl_holiday__seq", allocationSize = 1, initialValue= 1)
   
	private Long id;
	private Date holidayDate;
	private String holidayName;
	private Long createdBy;
	private Date lastUpdatedOn;
	
	@Column(name= "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(name= "holiday_date", unique = true, nullable = false)
	public Date getHolidayDate() {
		return holidayDate;
	}
	public void setHolidayDate(Date holidayDate) {
		this.holidayDate = holidayDate;
	}
	@Column(name= "holiday_name", nullable = false)
	public String getHolidayName() {
		return holidayName;
	}
	public void setHolidayName(String holidayName) {
		this.holidayName = holidayName;
	}
	@Column(name= "created_by", nullable = false)
	public Long getCreatedBy() {
		return createdBy;
	}
	public void setCreatedBy(Long createdBy) {
		this.createdBy = createdBy;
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
		return "tblHoliday [id=" + id + ", holidayDate=" + holidayDate + ", holidayName=" + holidayName + ", createdBy="
				+ createdBy + ", lastUpdatedOn=" + lastUpdatedOn + "]";
	}
	

}

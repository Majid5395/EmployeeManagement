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
@Table(name= "tbl_scheduler")
public class TblScheduler {
	
	@Id
	@GeneratedValue(generator = "tbl_scheduler_seq")
	@SequenceGenerator(name = "tbl_scheduler_seq", sequenceName = "tbl_scheduler_seq", allocationSize = 1, initialValue=5000)
	private Long id;
	private Date schedulerDate;
	private SchedulerType type;
	
	public enum SchedulerType{
		DAILY_ATTENDANCE_UPDATE, DAILY_NOTIFICATION_SEND, MONTHLY_WFH_UPDATE, YEARLY_LEAVE_UPDATE
	}
	
	@Column(name= "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(name = "scheduler_date", nullable = false, length= 23)
	@Temporal(TemporalType.TIMESTAMP)
	public Date getSchedulerDate() {
		return schedulerDate;
	}
	public void setSchedulerDate(Date schedulerDate) {
		this.schedulerDate = schedulerDate;
	}
	@Column(name= "type")
	public SchedulerType getType() {
		return type;
	}
	public void setType(SchedulerType type) {
		this.type = type;
	}
	@Override
	public String toString() {
		return "TblScheduler [id=" + id + ", schedulerDate=" + schedulerDate + ", type=" + type + "]";
	}
	
}

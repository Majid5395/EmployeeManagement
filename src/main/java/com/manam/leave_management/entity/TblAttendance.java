package com.manam.leave_management.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name= "tbl_attendance")
public class TblAttendance {
	@Id
	@GeneratedValue(generator = "tbl_attendance_seq")
	@SequenceGenerator(name = "tbl_attendance_seq", sequenceName = "tbl_attendance_seq", allocationSize = 1, initialValue=5000)
	private Long id;
	private Date date;
	private Long tblUser;
	private Date inTime;
	private Date outTime;
	private AttendanceStatus status;
	private Long enteredBy;
	private Long overriddenBy;
	
	public enum AttendanceStatus{
		PRESENT,WFH,LEAVE,ABSENT
	}
	
	@Column(name = "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(name= "date")
	public Date getDate() {
		return date;
	}
	public void setDate(Date date) {
		this.date = date;
	}
	@Column(name="user_id")
	@ManyToOne
	@JoinColumn(name="user_id", nullable=false)
	public Long getTblUser() {
		return tblUser;
	}
	public void setTblUser(Long tblUser) {
		this.tblUser = tblUser;
	}
	@Column(name= "in_time")
	@Temporal(TemporalType.TIMESTAMP)
	public Date getInTime() {
		return inTime;
	}
	public void setInTime(Date inTime) {
		this.inTime = inTime;
	}
	@Column(name= "out_time")
	@Temporal(TemporalType.TIMESTAMP)
	public Date getOutTime() {
		return outTime;
	}
	public void setOutTime(Date outTime) {
		this.outTime = outTime;
	}
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	public AttendanceStatus getStatus() {
		return status;
	}
	public void setStatus(AttendanceStatus status) {
		this.status = status;
	}
	
	@Column(name= "entered_by",nullable= false)
	public Long getEnteredBy() {
		return enteredBy;
	}
	
	public void setEnteredBy(Long enteredBy) {
		this.enteredBy = enteredBy;
	}
	@Column(name= "overridden_by", nullable= false)
	public Long getOverriddenBy() {
		return overriddenBy;
	}
	public void setOverriddenBy(Long overriddenBy) {
		this.overriddenBy = overriddenBy;
	}
	@Override
	public String toString() {
		return "TblAttendance [id=" + id + ", date=" + date + ", tblUser=" + tblUser + ", inTime=" + inTime
				+ ", outTime=" + outTime + ", status=" + status + ", enteredBy=" + enteredBy + ", overriddenBy="
				+ overriddenBy + "]";
	}
	
}

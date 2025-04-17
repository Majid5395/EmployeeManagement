package com.manam.leave_management.beans;

import java.util.Date;

import com.manam.leave_management.enums.Decision;
import com.manam.leave_management.enums.RequestType;

public class TblRequestLeaveBean {
	private Long id;
	private RequestType type;
	private Long userId;
	private String reason;
	private Date fromDate;
	private Date toDate;
	private Decision decision;
	private Long decidedBy;
	private int duration;
	
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public RequestType getType() {
		return type;
	}
	public void setType(RequestType type) {
		this.type = type;
	}
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	public String getReason() {
		return reason;
	}
	public void setReason(String reason) {
		this.reason = reason;
	}
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	public Decision getDecision() {
		return decision;
	}
	public void setDecision(Decision decision) {
		this.decision = decision;
		
	}
	public Long getDecidedBy() {
		return decidedBy;
	}
	public void setDecidedBy(Long decidedBy) {
		this.decidedBy = decidedBy;
	}
	public int getDuration() {
		return duration;
	}
	public void setDuration(int duration) {
		this.duration = duration;
	}
	@Override
	public String toString() {
		return "TblRequestLeaveBean [id=" + id + ", type=" + type + ", userId=" + userId + ", reason=" + reason
				+ ", fromDate=" + fromDate + ", toDate=" + toDate + ", decision=" + decision + ", decidedBy="
				+ decidedBy + ", duration=" + duration + ", getId()=" + getId() + ", getType()=" + getType()
				+ ", getUserId()=" + getUserId() + ", getReason()=" + getReason() + ", getFromDate()=" + getFromDate()
				+ ", getToDate()=" + getToDate() + ", getDecision()=" + getDecision() + ", getDecidedBy()="
				+ getDecidedBy() + ", getDuration()=" + getDuration() + ", getClass()=" + getClass() + ", hashCode()="
				+ hashCode() + ", toString()=" + super.toString() + "]";
	}

}

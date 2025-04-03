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
@Table(name= "tbl_request")
public class TblRequest {
	
	@Id
	@GeneratedValue(generator = "tbl_request_seq")
	@SequenceGenerator(name = "tbl_request_seq", sequenceName = "tbl_request_seq", allocationSize = 1, initialValue=5000)
	private Long id;
	private RequestType type;
	
	private Long userId;
	private String reason;
	private Date fromDate;
	private Date toDate;
	private String attachment;
	private Decision decision;
	private Long decidedBy;
	private Date lastUpdatedOn;
	
	public enum RequestType{
		LEAVE,WFH
	}
	
	public enum Decision{
		PENDING,REJECTED,APPROVED
	}

	@Column(name = "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(name = "type", nullable = false)
	public RequestType getType() {
		return type;
	}
	public void setType(RequestType type) {
		this.type = type;
	}
   
	@Column(name="user_id")
	@ManyToOne
	@JoinColumn(name="user_id", nullable=false)
	public Long getUserId() {
		return userId;
	}
	public void setUserId(Long userId) {
		this.userId = userId;
	}
	
	@Column(name = "reason", nullable = false)
	public String getReason() {
		return reason;
	}

	public void setReason(String reason) {
		this.reason = reason;
	}
	
	@Column(name = "from_date")
	public Date getFromDate() {
		return fromDate;
	}
	public void setFromDate(Date fromDate) {
		this.fromDate = fromDate;
	}
	@Column(name = "to_date")
	public Date getToDate() {
		return toDate;
	}
	public void setToDate(Date toDate) {
		this.toDate = toDate;
	}
	@Column(name = "attachment")
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
	}
	
	@Enumerated(EnumType.STRING)
	@Column(name = "decision")
	public Decision getDecision() {
		return decision;
	}
	public void setDecision(Decision decision) {
		this.decision = decision;
	}
	
	@Column(name = "decidedBy")
	public Long getDecidedBy() {
		return decidedBy;
	}
	public void setDecidedBy(Long decidedBy) {
		this.decidedBy = decidedBy;
	}
	 @Column(name = "last_updated_on", nullable = false, length= 23)
	 @Temporal(TemporalType.TIMESTAMP)
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}

	
}

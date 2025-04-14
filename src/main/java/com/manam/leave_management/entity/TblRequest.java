package com.manam.leave_management.entity;

import java.util.Date;
import java.util.List;

import com.manam.leave_management.enums.Decision;
import com.manam.leave_management.enums.RequestType;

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
	@SequenceGenerator(name = "tbl_request_seq", sequenceName = "tbl_request_seq", allocationSize = 1, initialValue=1)
	@Column(name = "id", unique = true, nullable = false)
	private Long id;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "type", nullable = false)
	private RequestType type;
	
	@Column(name = "reason", nullable = false)
	private String reason;
	
	@Column(name = "from_date")
	private Date fromDate;
	
	
	@Column(name = "to_date")
	private Date toDate;
	
	@Column(name = "attachment")
	private String attachment;
	
	@Enumerated(EnumType.STRING)
	@Column(name = "decision",nullable = false)
	private Decision decision;
	
	@Column(name = "decidedBy")
	private Long decidedBy;
	
	@Column(name = "last_updated_on", nullable = false, length= 23)
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastUpdatedOn;	
	
	@OneToMany(mappedBy = "request")
	private List<TblBalances> balances;
	
	
	@Column(name="deleted")
	private boolean deleted;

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
   
	@ManyToOne
	@JoinColumn(name = "user_id", nullable = false)
	private TblUser user;
	
	public String getReason() {
		return reason;
	}
	
	public List<TblBalances> getBalances() {
		return balances;
	}
	public void setBalances(List<TblBalances> balances) {
		this.balances = balances;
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
	public String getAttachment() {
		return attachment;
	}
	public void setAttachment(String attachment) {
		this.attachment = attachment;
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
	
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	public TblUser getUser() {
		return user;
	}
	public void setUser(TblUser user) {
		this.user = user;
	}
	public boolean isDeleted() {
		return deleted;
	}
	public void setDeleted(boolean deleted) {
		this.deleted = deleted;
	}

	
	
	
}

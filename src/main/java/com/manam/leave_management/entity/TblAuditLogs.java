package com.manam.leave_management.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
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
@Table(name= "tbl_audit_logs")
public class TblAuditLogs {
	
	@Id
	@GeneratedValue(generator = "tbl_audit__seq")
	@SequenceGenerator(name = "tbl_audit__seq", sequenceName = "tbl_audit__seq", allocationSize = 1, initialValue=5000)
	private Long id;
	private Long userId;
	private String action;
	private String tableName;
	private Long recordId;
	private Date timestamp;
	private String details;
	
	public enum AuditAction{
		CREATE, UPDATE, DELETE
	}
	
	@Column(name= "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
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
    @Column(nullable= false)
	public String getAction() {
		return action;
	}

	public void setAction(String action) {
		this.action = action;
	}
    @Column(name= "table_name", nullable= false)
	public String getTableName() {
		return tableName;
	}

	public void setTableName(String tableName) {
		this.tableName = tableName;
	}
    @Column(name= "record_id", nullable= false)
	public Long getRecordId() {
		return recordId;
	}

	public void setRecordId(Long recordId) {
		this.recordId = recordId;
	}
	@Column(name = "timestamp", nullable = false, length= 23)
	@Temporal(TemporalType.TIMESTAMP)
	public Date getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(Date timestamp) {
		this.timestamp = timestamp;
	}
    @Column(name= "details", columnDefinition= "TEXT")
	public String getDetails() {
		return details;
	}

	public void setDetails(String details) {
		this.details = details;
	}

	@Override
	public String toString() {
		return "TblAuditLogs [id=" + id + ", userId=" + userId + ", action=" + action + ", tableName=" + tableName
				+ ", recordId=" + recordId + ", timestamp=" + timestamp + ", details=" + details + "]";
	}
	

}

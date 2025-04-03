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
import lombok.ToString;


@ToString
@Entity
@Table(name= "tbl_notifications")
public class TblNotifications {

	@Id
	@GeneratedValue(generator = "tbl_notifications_seq")
	@SequenceGenerator(name = "tbl_notifications_seq", sequenceName = "tbl_notifications_seq", allocationSize = 1, initialValue=5000)
    private Long id;
	private Long userId;
	private NotificationType type;
	private String message;
	private Date createdOn;
	private NotificationStatus status;
	
	public enum NotificationStatus{
		READ,UNREAD
	}
	
	public enum NotificationType{
		REMINDER,ALERT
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
	public NotificationType getType() {
		return type;
	}
	public void setType(NotificationType type) {
		this.type = type;
	}
	@Column(nullable= false)
	public String getMessage() {
		return message;
	}

	@Column(nullable= false)
	public void setMessage(String message) {
		this.message = message;
	}
	@Column(name = "created_on", nullable = false, length= 23)
	@Temporal(TemporalType.TIMESTAMP)
	public Date getCreatedOn() {
		return createdOn;
	}
	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}
	@Enumerated(EnumType.STRING)
	@Column(nullable=false)
	public NotificationStatus getStatus() {
		return status;
	}
	public void setStatus(NotificationStatus status) {
		this.status = status;
	}
	
	
}

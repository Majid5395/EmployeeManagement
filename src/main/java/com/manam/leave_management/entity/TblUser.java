package com.manam.leave_management.entity;

import java.util.Date;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manam.leave_management.enums.UserStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.JoinColumn;

@Entity
@Table(name = "tbl_user")
public class TblUser {
	
	@Id
	@GeneratedValue(generator = "tbl_user_seq")
	@SequenceGenerator(name = "tbl_user_seq", sequenceName = "tbl_user_seq", allocationSize = 1, initialValue = 1)
	private Long id;

	@Column(name = "login_id", unique = true, nullable = false, length = 50)
	private String loginId; // Fixed typo (was "longinId")

	@Column(name = "email_id", unique = true, nullable = false, length = 255)
	private String emailId;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "password", nullable = false)
	private String password;
	
	@Column(length = 100)
	private String designation;

	@Column(name = "token")
	private String token;

	@Column(name = "card_no")
	private String cardNo;

	@Column(name = "last_updated_on", nullable = false)
	@Temporal(TemporalType.TIMESTAMP)
	private Date lastUpdatedOn;

	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private UserStatus status;
	
	@Column(name = "work_experience")
	private String experience;
	
	
	  @ManyToMany
	    @JoinTable(
	        name = "user_roles",
	        joinColumns = @JoinColumn(name = "user_id"),
	        inverseJoinColumns = @JoinColumn(name = "role_id")
	    )
	    @JsonIgnore
	    private Set<TblRole> roles = new HashSet<>();
	
	
	
	@OneToMany
	private List<TblBalanceLogs> balanceLogs;
	@OneToMany(mappedBy = "user")
	private List<TblRequest> request;
	@OneToMany(mappedBy = "user")
	private List<TblBalances> balances;
	@OneToMany
	private List<TblAttendance> attendance;
	@OneToMany
	private List<TblNotifications> notifications;
	@OneToMany
	private List<TblAuditLogs> auditLogs;
	
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getLoginId() {
		return loginId;
	}

	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}

	public String getEmailId() {
		return emailId;
	}

	public void setEmailId(String emailId) {
		this.emailId = emailId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
	public String getDesignation() {
		return designation;
	}

	public Set<TblRole> getRoles() {
		return roles;
	}

	public void setRoles(Set<TblRole> roles) {
		this.roles = roles;
	}

	public void setDesignation(String designation) {
		this.designation = designation;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getCardNo() {
		return cardNo;
	}

	public void setCardNo(String cardNo) {
		this.cardNo = cardNo;
	}

	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}

	public UserStatus getStatus() {
		return status;
	}

	public void setStatus(UserStatus status) {
		this.status = status;
	}
    public void generateNewToken() {
	        this.token = UUID.randomUUID().toString();
	    }

	public List<TblBalanceLogs> getBalanceLogs() {
		return balanceLogs;
	}

	public void setBalanceLogs(List<TblBalanceLogs> balanceLogs) {
		this.balanceLogs = balanceLogs;
	}

	public List<TblRequest> getRequest() {
		return request;
	}

	public void setRequest(List<TblRequest> request) {
		this.request = request;
	}

	public List<TblBalances> getBalances() {
		return balances;
	}

	public void setBalances(List<TblBalances> balances) {
		this.balances = balances;
	}

	public List<TblAttendance> getAttendance() {
		return attendance;
	}

	public void setAttendance(List<TblAttendance> attendance) {
		this.attendance = attendance;
	}

	public List<TblNotifications> getNotifications() {
		return notifications;
	}

	public void setNotifications(List<TblNotifications> notifications) {
		this.notifications = notifications;
	}

	public List<TblAuditLogs> getAuditLogs() {
		return auditLogs;
	}

	public void setAuditLogs(List<TblAuditLogs> auditLogs) {
		this.auditLogs = auditLogs;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	
	
	
	

	
}

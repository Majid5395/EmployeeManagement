package com.manam.leave_management.beans;

import java.util.Date;
import java.util.List;
import java.util.Set;
import java.util.UUID;

import com.manam.leave_management.enums.UserStatus;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
public class TblUserBean {
	
	private Long id;
	private String loginId;
	private String emailId;
	private String name;
	private String password;
	private String designation;
	private String token;
	private String cardNo;
	private UserStatus status;
	private Date lastUpdatedOn;
	
	private List<Long> roleIds;   //Set<Tblrole>
	
	public void generateNewToken() {
        this.token = UUID.randomUUID().toString();
    }
	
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
	public UserStatus getStatus() {
		return status;
	}
	public void setStatus(UserStatus status) {
		this.status = status;
	}
	
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	
	
	@Override
	public String toString() {
		return "TblUserBean [id=" + id + ", loginId=" + loginId + ", emailId=" + emailId + ", name=" + name
				+ ", password=" + password + ", designation=" + designation + ", token=" + token + ", cardNo=" + cardNo
				+ ", status=" + status + ", lastUpdatedOn=" + lastUpdatedOn + ", roleId=" + roleIds + "]";
	}
	public List<Long> getRoleIds() {
		return roleIds;
	}
	public void setRoleIds(List<Long> roleIds) {
		this.roleIds = roleIds;
	}
	
	
	
}

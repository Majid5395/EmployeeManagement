package com.manam.leave_management.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name= "tbl_balances")
public class TblBalances {
	
	@Id
	@GeneratedValue(generator = "tbl_balances_seq")
	@SequenceGenerator(name = "tbl_balances_seq", sequenceName = "tbl_balances_seq", allocationSize = 1, initialValue=5000)
	private Long id;
	private int leaveBalance;
	private int wfhBalance;
	private Long tblUser;
	private int annualLeaveAllocation;
	private int monthlyWfhAllocation;
	private Date lastUpdatedOn;
	private String sign;
	

	@Column(name = "id", unique = true, nullable = false)
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	@Column(name = "leave_balance", nullable = false, columnDefinition = "INT DEFAULT 0")
	public int getLeaveBalance() {
		return leaveBalance;
	}
	public void setLeaveBalance(int leaveBalance) {
		this.leaveBalance = leaveBalance;
	}
	@Column(name = "wfh_balance", nullable = false, columnDefinition = "INT DEFAULT 0")
	public int getWfhBalance() {
		return wfhBalance;
	}
	public void setWfhBalance(int wfhBalance) {
		this.wfhBalance = wfhBalance;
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
	@Column(columnDefinition = "INT DEFAULT 0")
	public int getAnnualLeaveAllocation() {
		return annualLeaveAllocation;
	}
	public void setAnnualLeaveAllocation(int annualLeaveAllocation) {
		this.annualLeaveAllocation = annualLeaveAllocation;
	}
    @Column(columnDefinition = "INT DEFAULT 0")
	public int getMonthlyWfhAllocation() {
		return monthlyWfhAllocation;
	}
	public void setMonthlyWfhAllocation(int monthlyWfhAllocation) {
		this.monthlyWfhAllocation = monthlyWfhAllocation;
	}
	
	@Column(name = "last_updated_on", nullable = false, length= 23)
	@Temporal(TemporalType.TIMESTAMP)
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}
	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
	@Column(name= "sign", columnDefinition= "TEXT")
	public String getSign() {
		return sign;
	}
	public void setSign(String sign) {
		this.sign = sign;
	}
	@Override
	public String toString() {
		return "TblBalances [id=" + id + ", leaveBalance=" + leaveBalance + ", wfhBalance=" + wfhBalance + ", tblUser="
				+ tblUser + ", annualLeaveAllocation=" + annualLeaveAllocation + ", monthlyWfhAllocation="
				+ monthlyWfhAllocation + ", lastUpdatedOn=" + lastUpdatedOn + ", sign=" + sign + "]";
	}
}

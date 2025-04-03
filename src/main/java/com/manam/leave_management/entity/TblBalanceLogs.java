package com.manam.leave_management.entity;

import java.util.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name= "tbl_balance_logs")
public class TblBalanceLogs {
	
	@Id
	@GeneratedValue(generator = "tbl_balances_logs_seq")
	@SequenceGenerator(name = "tbl_balances_logs_seq", sequenceName = "tbl_balances_logs_seq", allocationSize = 1, initialValue=5000)
	private long id;
	private String type;
	private Long tblUser;
	private int month;
	private int year;
	private int allocatedBalance;
	private int usedBalance;
	private int carriedOver;
	private Long doneBy;
	private Date lastUpdatedOn;
	//private int prevWfhBalance;
	

	@Column(name = "id", unique = true, nullable = false)
	public long getId() {
		return id;
	}
	public void setId(long id) {
		this.id = id;
	}
	@Column(name = "type", nullable = false)
	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}
   
   
	@Column(name="done_by")
	public Long getDoneBy() {
		return doneBy;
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

	public void setDoneBy(Long doneBy) {
		this.doneBy = doneBy;
	}
    @Column(name = "last_updated_on", nullable = false, length= 23)
    @Temporal(TemporalType.TIMESTAMP)
	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
    @Column(nullable = false)
	public int getMonth() {
		return month;
	}

	public void setMonth(int month) {
		this.month = month;
	}
	@Column(nullable = false)
	public int getYear() {
		return year;
	}

	public void setYear(int year) {
		this.year = year;
	}
	@Column(columnDefinition = "INT DEFAULT 0")
	public int getAllocatedBalance() {
		return allocatedBalance;
	}

	public void setAllocatedBalance(int allocatedBalance) {
		this.allocatedBalance = allocatedBalance;
	}
	@Column(columnDefinition = "INT DEFAULT 0")
	public int getUsedBalance() {
		return usedBalance;
	}

	public void setUsedBalance(int usedBalance) {
		this.usedBalance = usedBalance;
	}
    @Column(columnDefinition = "INT DEFAULT 0")
	public int getCarriedOver() {
		return carriedOver;
	}

	public void setCarriedOver(int carriedOver) {
		this.carriedOver = carriedOver;
	}
  
	@Override
	public String toString() {
		return "TblBalanceLogs [id=" + id + ", type=" + type + ", tblUser=" + tblUser + ", month=" + month + ", year="
				+ year + ", allocatedBalance=" + allocatedBalance + ", usedBalance=" + usedBalance + ", carriedOver="
				+ carriedOver + ", doneBy=" + doneBy + ", lastUpdatedOn=" + lastUpdatedOn + "]";
	}
}

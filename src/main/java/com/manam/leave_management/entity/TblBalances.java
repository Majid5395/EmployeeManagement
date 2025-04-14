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
@Table(name = "tbl_balances")
public class TblBalances {

    @Id
    @GeneratedValue(generator = "tbl_balances_seq")
    @SequenceGenerator(name = "tbl_balances_seq", sequenceName = "tbl_balances_seq", allocationSize = 1, initialValue = 5000)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private TblUser user;

    @ManyToOne
    @JoinColumn(name = "leave_type_id", nullable = false)
    private TblLeaveType leaveType;

    @Column(name = "allocated_balance", columnDefinition = "INT DEFAULT 0")
    private int allocatedBalance;

    @Column(name = "used", columnDefinition = "INT DEFAULT 0")
    private int used;

    @Column(name = "pending", columnDefinition = "INT DEFAULT 0")
    private int pending;//number of leave days requested but not yet approved or rejected

    @Column(name = "last_updated_on", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdatedOn;

    @Column(name = "sign", columnDefinition = "TEXT")
    private String sign;

    @ManyToOne
    @JoinColumn(name = "request_id")
    private TblRequest request;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TblUser getUser() {
		return user;
	}

	public void setUser(TblUser user) {
		this.user = user;
	}

	public TblLeaveType getLeaveType() {
		return leaveType;
	}

	public void setLeaveType(TblLeaveType leaveType) {
		this.leaveType = leaveType;
	}

	public int getAllocatedBalance() {
		return allocatedBalance;
	}

	public void setAllocatedBalance(int allocatedBalance) {
		this.allocatedBalance = allocatedBalance;
	}

	public int getUsed() {
		return used;
	}

	public void setUsed(int used) {
		this.used = used;
	}

	public int getPending() {
		return pending;
	}

	public void setPending(int pending) {
		this.pending = pending;
	}

	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}

	public String getSign() {
		return sign;
	}

	public void setSign(String sign) {
		this.sign = sign;
	}

	public TblRequest getRequest() {
		return request;
	}

	public void setRequest(TblRequest request) {
		this.request = request;
	}
    
    
}



	



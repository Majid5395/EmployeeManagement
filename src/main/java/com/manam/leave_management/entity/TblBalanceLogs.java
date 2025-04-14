package com.manam.leave_management.entity;

import java.util.Date;

import com.manam.leave_management.enums.BalanceType;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "tbl_balance_logs")
public class TblBalanceLogs {

    @Id
    @GeneratedValue(generator = "tbl_balance_logs_seq")
    @SequenceGenerator(name = "tbl_balance_logs_seq", sequenceName = "tbl_balance_logs_seq", allocationSize = 1, initialValue = 5000)
    private long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private BalanceType type;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private TblUser user;

    @ManyToOne
    @JoinColumn(name = "leave_type_id", nullable = false)
    private TblLeaveType tblLeaveType;

    @Column(name = "allocated_balance", nullable = false, columnDefinition = "INT DEFAULT 0")
    private int allocatedBalance;

    @Column(name = "used_balance", nullable = false, columnDefinition = "INT DEFAULT 0")
    private int usedBalance;

    @Column(name = "carried_over", columnDefinition = "INT DEFAULT 0")
    private int carriedOver;

    @Column(name = "created_on", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date createdOn;

    @Column(name = "done_by")
    private Long doneBy;

    @Column(name = "last_updated_on", nullable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdatedOn;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public BalanceType getType() {
		return type;
	}

	public void setType(BalanceType type) {
		this.type = type;
	}

	

	public TblUser getUser() {
		return user;
	}

	public void setUser(TblUser user) {
		this.user = user;
	}

	public TblLeaveType getTblLeaveType() {
		return tblLeaveType;
	}

	public void setTblLeaveType(TblLeaveType tblLeaveType) {
		this.tblLeaveType = tblLeaveType;
	}

	public int getAllocatedBalance() {
		return allocatedBalance;
	}

	public void setAllocatedBalance(int allocatedBalance) {
		this.allocatedBalance = allocatedBalance;
	}

	public int getUsedBalance() {
		return usedBalance;
	}

	public void setUsedBalance(int usedBalance) {
		this.usedBalance = usedBalance;
	}

	public int getCarriedOver() {
		return carriedOver;
	}

	public void setCarriedOver(int carriedOver) {
		this.carriedOver = carriedOver;
	}

	public Date getCreatedOn() {
		return createdOn;
	}

	public void setCreatedOn(Date createdOn) {
		this.createdOn = createdOn;
	}

	public Long getDoneBy() {
		return doneBy;
	}

	public void setDoneBy(Long doneBy) {
		this.doneBy = doneBy;
	}

	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
    
    
}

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
@Table(name = "tbl_leave_policy")
public class TblLeavePolicy {

    @Id
    @GeneratedValue(generator = "tbl_leave_policy_seq")
    @SequenceGenerator(name = "tbl_leave_policy_seq", sequenceName = "tbl_leave_policy_seq", allocationSize = 1)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "leave_type_id", nullable = false)
    private TblLeaveType leaveType;

    @Column(name = "min_experience_years", nullable = false)
    private int minExperienceYears;

    @Column(name = "max_experience_years", nullable = false)
    private int maxExperienceYears;

    @Column(name = "annual_allocation")
    private int annualAllocation;

    @Column(name = "monthly_allocation")
    private int monthlyAllocation;

    @Column(name = "is_active", nullable = false)
    private boolean isActive;

    @Column(name = "last_updated_on")
    @Temporal(TemporalType.TIMESTAMP)
    private Date lastUpdatedOn;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public TblLeaveType getLeaveType() {
		return leaveType;
	}

	public void setLeaveType(TblLeaveType leaveType) {
		this.leaveType = leaveType;
	}

	public int getMinExperienceYears() {
		return minExperienceYears;
	}

	public void setMinExperienceYears(int minExperienceYears) {
		this.minExperienceYears = minExperienceYears;
	}

	public int getMaxExperienceYears() {
		return maxExperienceYears;
	}

	public void setMaxExperienceYears(int maxExperienceYears) {
		this.maxExperienceYears = maxExperienceYears;
	}

	public int getAnnualAllocation() {
		return annualAllocation;
	}

	public void setAnnualAllocation(int annualAllocation) {
		this.annualAllocation = annualAllocation;
	}

	public int getMonthlyAllocation() {
		return monthlyAllocation;
	}

	public void setMonthlyAllocation(int monthlyAllocation) {
		this.monthlyAllocation = monthlyAllocation;
	}

	public boolean isActive() {
		return isActive;
	}

	public void setActive(boolean isActive) {
		this.isActive = isActive;
	}

	public Date getLastUpdatedOn() {
		return lastUpdatedOn;
	}

	public void setLastUpdatedOn(Date lastUpdatedOn) {
		this.lastUpdatedOn = lastUpdatedOn;
	}
    
    
}
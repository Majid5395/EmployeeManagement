package com.manam.leave_management.beans;

import com.manam.leave_management.enums.RoleName;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
public class TblRoleBean {
	
	private Long id;
	private RoleName roleName;
//	private Long userId;
	public Long getId() {
		return id;
	}
	public void setId(Long id) {
		this.id = id;
	}
	public RoleName getRoleName() {
		return roleName;
	}
	public void setRoleName(RoleName roleName) {
		this.roleName = roleName;
	}
//	public Long getUserId() {
//		return userId;
//	}
//	public void setUserId(Long userId) {
//		this.userId = userId;
//	}
	@Override
	public String toString() {
		return "TblRoleBean [id=" + id + ", roleName=" + roleName +  "]";
	}

}

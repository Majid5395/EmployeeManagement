package com.manam.leave_management.entity;

import java.util.HashSet;
import java.util.Set;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.manam.leave_management.enums.RoleName;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;



@Entity

@Table(name= "tbl_role")
public class TblRole {
	
	@Id
	@GeneratedValue(generator = "tbl_role_seq")
	@SequenceGenerator(name = "tbl_role_seq", sequenceName = "tbl_role_seq", allocationSize = 1, initialValue=1)
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name = "role_name", nullable = false, unique = true)
	private RoleName roleName;

//	@ManyToOne(fetch = FetchType.LAZY)
//	@JoinColumn(name = "user_id", nullable = false)  // Fixed column name
//	private TblUser user;
	
	@ManyToMany(mappedBy = "roles")
    @JsonIgnore
    private Set<TblUser> users = new HashSet<>();

	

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

//	public TblUser getUser() {
//		return user;
//	}
//
//	public void setUser(TblUser user) {
//		this.user = user;
//	}

	@Override
	public String toString() {
		return "TblRole [id=" + id + ", roleName=" + roleName + "]";
	}
}

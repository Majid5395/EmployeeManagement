package com.manam.leave_management.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.manam.leave_management.beans.TblRoleBean;
import com.manam.leave_management.entity.TblRole;
import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.repository.TblRoleRepository;
import com.manam.leave_management.repository.TblUserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TblRoleService {
	
	@Autowired
	private TblRoleRepository tblRoleRepository;
	
	@Autowired
	private TblUserRepository tblUserRepository;
	
	private static final Logger logger = LoggerFactory.getLogger(TblRoleService.class);


	public TblRoleBean saveRole(TblRoleBean roleBean) {
		logger.info("Inside role service");		
		 TblRole tblRole=new TblRole();
		 tblRole.setRoleName(roleBean.getRoleName());
		 TblRole createdRole =tblRoleRepository.save(tblRole);
		 
		 TblRoleBean response = new TblRoleBean();
		 response.setId(createdRole.getId());
		 response.setRoleName(createdRole.getRoleName());
		
		return response;
	}


	public TblRoleBean updateRole( TblRoleBean roleBean) {
		long id = roleBean.getId();
		
	     Optional<TblRole> roleOpt = tblRoleRepository.findById(id);
	     
	     if(!roleOpt.isPresent()) {
	    	 throw new EntityNotFoundException("Role not found for ID" + id);
	    	 
	     }
	     
	     
	          TblRole role = roleOpt.get() ;
	         role.setRoleName(roleBean.getRoleName());
	         TblRole updatedRole =  tblRoleRepository.save(role);
	         
	         TblRoleBean response = new TblRoleBean();
	         response.setId(updatedRole.getId());
	         response.setRoleName(updatedRole.getRoleName());
	         
		return response;
	}


	public boolean deleteRole(TblRoleBean payload) {
		
		long id = payload.getId();
		// Check if role exists
		Optional<TblRole> roleOpt = tblRoleRepository.findById(id);
		if (!roleOpt.isPresent()) {
			throw new EntityNotFoundException("Role not found with ID: " + id);
		}
		// Delete role roles first (if necessary)
		TblRole role = roleOpt.get();
		//roleRepository.deleteAll(user.getTblRole()); // Optional: If cascading is not enabled
		// Delete role
		tblRoleRepository.deleteById(role.getId());
		return true; // Return true if deletion is successful
	}


	public TblRoleBean getRoleById(Long id) {
		
	// take role from repo by using  id 
	Optional<TblRole> OptRole=	tblRoleRepository.findById(id);
	// create roleBean because return type is bean not entity
	TblRoleBean roleBean= new TblRoleBean();
	
	// checking the role is present or not
	if(!OptRole.isPresent()) {
		throw new EntityNotFoundException("Role not found with id"+ id);
	}
	else {
		// if present then take role from OptRole 
	TblRole role = OptRole.get();
		// get value from role and set into the roleBean
		roleBean.setId(role.getId());
		roleBean.setRoleName(role.getRoleName());

	logger.info("log",roleBean);
    
    return roleBean;
		
	}
		
	}


	public List<TblRoleBean> getAllRoles() {
		// create bean because return type is list of bean
		List<TblRoleBean> roleBean = new  ArrayList<TblRoleBean>();
		// fetch all roles
	    List<TblRole> listRole = tblRoleRepository.findAll();
	    // fetch the role one by one and set into the bean
	    for(TblRole role : listRole) {
	    	
	    	TblRoleBean bean = new TblRoleBean();
	    	bean.setId(role.getId());
	    	bean.setRoleName(role.getRoleName());
	    	
	    // add bean to roleBean because return type is listOfRoleBean
	    	roleBean.add(bean);
	    	  	
	    }
		return roleBean;
	}

}

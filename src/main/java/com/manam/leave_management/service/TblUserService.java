package com.manam.leave_management.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.manam.leave_management.beans.TblUserBean;
import com.manam.leave_management.entity.TblRole;
import com.manam.leave_management.entity.TblUser;
import com.manam.leave_management.enums.RoleName;
import com.manam.leave_management.repository.TblRoleRepository;
import com.manam.leave_management.repository.TblUserRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class TblUserService {
	@Autowired
	private TblUserRepository userRepository;

	@Autowired
	private TblRoleRepository roleRepository;
	
	private static Logger log = LoggerFactory.getLogger(TblUserService.class);

	// create user
	public TblUserBean saveUser(TblUserBean newUser) {
		log.info("TblUser request : " + newUser.toString());
		TblUser user = new TblUser();
		user.setLoginId(newUser.getLoginId());
		user.setEmailId(newUser.getEmailId());
		user.setName(newUser.getName());
		user.setPassword(newUser.getPassword());
		user.setDesignation(newUser.getDesignation());
		user.setStatus(newUser.getStatus());
		user.setExperience(newUser.getExperience());
		user.setLastUpdatedOn(new Date());
		user.setToken(String.valueOf(UUID.randomUUID()));
		log.info("UUID is:: "+user.getToken());
		// set roles
		Set<TblRole> roles = new HashSet<>();
		//Set<Long> roleIds = newUser.getRoleIds();
		for (Long roleId : newUser.getRoleIds()) {
			// verify role exist or not, if role does not exit throw error
			Optional<TblRole> roleRecord = roleRepository.findById(roleId);
			if (roleRecord.isPresent()) {
				roles.add(roleRecord.get());
			}
		}
		user.setRoles(roles);
		TblUser savedUser = userRepository.save(user);
		newUser.setId(savedUser.getId());
		newUser.setToken(savedUser.getToken());
		return newUser;
	}

	// update user
	public TblUserBean updateUser(Long id, TblUserBean updatedUser) {
		Optional<TblUser> userOpt = userRepository.findById(id);
		if (!userOpt.isPresent()) {
			throw new EntityNotFoundException("User not found for ID: " + id);
		}
		TblUser user = userOpt.get();
		// Update existing user details
		user.setLoginId(updatedUser.getLoginId());
		user.setEmailId(updatedUser.getEmailId());
		user.setName(updatedUser.getName());
		user.setPassword(updatedUser.getPassword());
		user.setDesignation(updatedUser.getDesignation());
		user.setCardNo(updatedUser.getCardNo());
		user.setStatus(updatedUser.getStatus());
		user.setLastUpdatedOn(new Date());
		user.setExperience(updatedUser.getExperience());
		user.setId(id);
		
		Set<TblRole> roles = new HashSet<>();
		//Set<Long> roleIds = newUser.getRoleIds();
		for (Long roleId : updatedUser.getRoleIds()) {
			// verify role exist or not, if role does not exit throw error
			Optional<TblRole> roleRecord = roleRepository.findById(roleId);
			if (roleRecord.isPresent()) {
				roles.add(roleRecord.get());
			}
		}
		user.setRoles(roles);
		TblUser savedUser = userRepository.save(user);
		updatedUser.setId(savedUser.getId());
		return updatedUser;
	}

	public ResponseEntity<Map<String, Object>> deleteUser(Long id) {
		// Check if user exists
		Optional<TblUser> userOpt = userRepository.findById(id);
		if (!userOpt.isPresent()) {
			throw new EntityNotFoundException("User not found with ID: " + id);
		}
		// Delete user roles first (if necessary)
		TblUser user = userOpt.get();
	//	roleRepository.deleteAll(user.getTblRole()); // Optional: If cascading is not enabled
		// Delete user
		userRepository.deleteById(user.getId());

		  // Create JSON response 
        Map<String, Object> response = new HashMap<>();
        response.put("status", "success");
        response.put("message", "User deleted successfully");
        response.put("userId", id);

        return ResponseEntity.ok(response);
	}

	public TblUserBean getUserById(Long id) {
		
		// take the userData from repo using id and save into the UserOpt
		Optional<TblUser> userOpt = userRepository.findById(id);
		// create tblBean object  beacuse return type is bean
		TblUserBean bean = new TblUserBean();
		// checking user is present or not
		if (!userOpt.isPresent()) {
			throw new EntityNotFoundException("User not found with ID: " + id);// if he is not present throw an exception
		} else {
			// if user is present get user from opt 
			TblUser user = userOpt.get();
			// get value from user and set to bean
			bean.setId(user.getId());
			bean.setLoginId(user.getLoginId());
			bean.setName(user.getName());
			bean.setEmailId(user.getEmailId());
			bean.setPassword(user.getPassword());
			bean.setDesignation(user.getDesignation());
			bean.setCardNo(user.getCardNo());
			bean.setStatus(user.getStatus());
			bean.setLastUpdatedOn(user.getLastUpdatedOn());
			bean.setToken(user.getToken());
		
			List<Long> list = new ArrayList<Long>();
			// role type in User entity having Set<tblrole > and bean having list<long>
			// so fetch user role id and add to the list of long 
			for(TblRole role1:user.getRoles()) {
				// add the role id here 
				list.add(role1.getId());
			}
			//list of long set to the bean
			bean.setRoleIds(list);
		}
// return the bean
		return bean;
	}

	public List<TblUserBean> getAllUsers() {

		List<TblUserBean> list = new ArrayList<TblUserBean>();
		
		// Get the data from repo and put inside the userList
		List<TblUser> userList = userRepository.findAll();
        // finally we return the list<TbluserBean> 
		//so get List<tblUser> and add to List<tblUserBean> Using below logic
		
		for (TblUser user : userList) {

			TblUserBean userBean = new TblUserBean();
			userBean.setId(user.getId());
			userBean.setLoginId(user.getLoginId());
			userBean.setName(user.getName());
			userBean.setEmailId(user.getEmailId());
			userBean.setPassword(user.getPassword());
			userBean.setDesignation(user.getDesignation());
			userBean.setCardNo(user.getCardNo());
			userBean.setStatus(user.getStatus());
			userBean.setLastUpdatedOn(user.getLastUpdatedOn());
			userBean.setToken(user.getToken());
			
			// role type in User entity having Set<tblrole > and bean having list<long>
			// so fetch user role id and add to the list of long 
            List<Long> list1= new ArrayList<Long>();
            
            for(TblRole tbl :user.getRoles()) {
            	list1.add(tbl.getId());
            }
            // add list<long> to userbean
            userBean.setRoleIds(list1);
            // lastly one by one add all user bean to a list and return the list
			list.add(userBean);

		}
		return list;
	}

}

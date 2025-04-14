package com.manam.leave_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.manam.leave_management.entity.TblUser;

@Repository
public interface TblUserRepository extends JpaRepository<TblUser, Long>  {
	
	    TblUser findByLoginId(String loginId);
	    TblUser findByEmailId(String emailId);
	    TblUser findByToken(String token);
        TblUser findByLoginIdAndToken(String loginId,String token);

}


    package com.manam.leave_management.controllers;

    import java.util.List;

    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.*;

import com.manam.leave_management.beans.TblHolidayBean;
import com.manam.leave_management.beans.TblRoleBean;
import com.manam.leave_management.enums.ResponseStatus;
import com.manam.leave_management.exceptions.AuthenticationFailedException;
import com.manam.leave_management.model.ApiRequest;
import com.manam.leave_management.model.ApiResponse;
import com.manam.leave_management.service.AuthService;
import com.manam.leave_management.service.TblRoleService;

    @RestController
    @RequestMapping("/roles")
    public class TblRoleController {

    	@Autowired
    	private TblRoleService tblRoleService;
    	
    	@Autowired
    	AuthService authService;
    	
    	// private static final Logger logger = LoggerFactory.getLogger(TblRoleController.class);

    	@PostMapping("/saveRole")
    	public  ResponseEntity<ApiResponse<?>>addHoliday(@RequestBody ApiRequest<TblRoleBean> request)
	    		throws AuthenticationFailedException {
	    	
			String loginId = request.getLoginId();
			System.out.println("LoginId: " + loginId);
			String token = request.getToken();

			// Check if user is authenticated or not
			// if false
			if (!authService.isAuthenticated(loginId, token)) {
				throw new AuthenticationFailedException("Invalid loginid or token!");
			}

			TblRoleBean payload = request.getPayload();
	    	
	    	System.out.println("Inside user controller");
	    	TblRoleBean save = tblRoleService.saveRole(payload);
	        return ResponseEntity.status(HttpStatus.CREATED)
					.body(ApiResponse.builder().status(ResponseStatus.CREATED.name())
							.statusCode(ResponseStatus.CREATED.code()).statusDesc("saveRole Success").loginId(loginId)
							.token(token).data(save).build());
    		
    	}

        @PutMapping("/updateRole")
    	public  ResponseEntity<ApiResponse<?>>updateRole(@RequestBody ApiRequest<TblRoleBean> request)
	    		throws AuthenticationFailedException {
	    	
			String loginId = request.getLoginId();
			System.out.println("LoginId: " + loginId);
			String token = request.getToken();

			// Check if user is authenticated or not
			// if false
			if (!authService.isAuthenticated(loginId, token)) {
				throw new AuthenticationFailedException("Invalid loginid or token!");
			}
			
            TblRoleBean payload = request.getPayload();
	    	
	    	System.out.println("Inside user controller");
	    	TblRoleBean update = tblRoleService.saveRole(payload);
	        return ResponseEntity.status(HttpStatus.CREATED)
					.body(ApiResponse.builder().status(ResponseStatus.CREATED.name())
							.statusCode(ResponseStatus.CREATED.code()).statusDesc("Update role Successfully").loginId(loginId)
							.token(token).data(update).build());

    	    }
        
        @DeleteMapping("/deleterole")
        public ResponseEntity<ApiResponse<?>>deleteRole(@RequestBody ApiRequest<TblRoleBean> request)
	    		throws AuthenticationFailedException {
	    	
			String loginId = request.getLoginId();
			System.out.println("LoginId: " + loginId);
			String token = request.getToken();

			// Check if user is authenticated or not
			// if false
			if (!authService.isAuthenticated(loginId, token)) {
				throw new AuthenticationFailedException("Invalid loginid or token!");
			}
			
            TblRoleBean payload = request.getPayload();
            
            try {
            	tblRoleService.deleteRole(payload); // Assume it returns boolean

    			return ResponseEntity.status(HttpStatus.OK)
    					.body(ApiResponse.builder().status(ResponseStatus.SUCCESS.name())
    							.statusCode(ResponseStatus.SUCCESS.code()).statusDesc("Role deleted successfully")
    							.loginId(loginId).token(token).build());
    		} catch (Exception ex) {
    			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ApiResponse.builder()
    					.status(ResponseStatus.FAILURE.name()).statusCode(ResponseStatus.FAILURE.code())
    					.statusDesc("role not found or could not be deleted").loginId(loginId).token(token).build());
    		}
        }
        @GetMapping("/getRoleBy/{id}")
        public  ResponseEntity<TblRoleBean> getRoleById(@PathVariable("id") Long id){
        	TblRoleBean role= tblRoleService.getRoleById(id);
        	return ResponseEntity.ok(role);
        }
        @GetMapping("/getAllRoles")
        public ResponseEntity<List<TblRoleBean>> getAllRoles() {
            List<TblRoleBean> roles = tblRoleService.getAllRoles();
            return ResponseEntity.ok(roles);
        }
    }



    package com.manam.leave_management.controllers;

    import java.util.List;

    import org.slf4j.Logger;
    import org.slf4j.LoggerFactory;
    import org.springframework.beans.factory.annotation.Autowired;
    import org.springframework.http.HttpStatus;
    import org.springframework.http.ResponseEntity;
    import org.springframework.web.bind.annotation.DeleteMapping;
    import org.springframework.web.bind.annotation.GetMapping;
    import org.springframework.web.bind.annotation.PathVariable;
    import org.springframework.web.bind.annotation.PostMapping;
    import org.springframework.web.bind.annotation.PutMapping;
    import org.springframework.web.bind.annotation.RequestBody;
    import org.springframework.web.bind.annotation.RequestMapping;
    import org.springframework.web.bind.annotation.RestController;
    import com.manam.leave_management.beans.TblRoleBean;
    import com.manam.leave_management.service.TblRoleService;

    @RestController
    @RequestMapping("roles")
    public class TblRoleController {

    	@Autowired
    	private TblRoleService tblRoleService;
    	
    	private static final Logger logger = LoggerFactory.getLogger(TblRoleController.class);

    	@PostMapping("/saveRole")
    	public ResponseEntity<TblRoleBean> saveRole(@RequestBody TblRoleBean newBean){
    		logger.info("Inside role controller class");
    		TblRoleBean saveRole = tblRoleService.saveRole(newBean);
    	        return ResponseEntity.status(HttpStatus.CREATED).body(saveRole);
    		
    	}

        @PutMapping("/updateRole/{id}")
    	public ResponseEntity<TblRoleBean> updateRole(@PathVariable("id") Long id, @RequestBody TblRoleBean updatedRole) {
    	    TblRoleBean updated = tblRoleService.updateRole(id, updatedRole);
    	        return ResponseEntity.ok(updated);
    	    }
        
        @DeleteMapping("/deleterole/{id}")
        public ResponseEntity<String> deleteRole(@PathVariable("id") Long id) {
            boolean success = tblRoleService.deleteRole(id);
            return success ? ResponseEntity.ok("Role  deleted successfully") :
                    ResponseEntity.status(HttpStatus.FORBIDDEN).body("Access Denied");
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


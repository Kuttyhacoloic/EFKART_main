package com.efarmkart.app.controller.adminController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.efarmkart.app.response.ApiResponse;
import com.efarmkart.app.service.adminService.AccessLogService;

import lombok.Data;
import lombok.RequiredArgsConstructor;

import com.efarmkart.app.exception.ResourceNotFoundException;
import com.efarmkart.app.model.adminModel.*;

@RestController
@RequestMapping("/api/acesslog/")
@Data
@RequiredArgsConstructor
public class AcessLogController {

	@Autowired
	private AccessLogService acessLog;
	
	@GetMapping("/all")
	public ResponseEntity<ApiResponse<List<AccessLog>>> getAllEmployee(){
		
		try {
			List<AccessLog> accesslog = acessLog.getAllLogs();
			return ResponseEntity.ok(new ApiResponse<>("Logs found", accesslog , true));
			
		} catch (Exception e) {
			List<AccessLog> accesslog = acessLog.getAllLogs();
			return ResponseEntity.ok(new ApiResponse<>("Logs not found ", null, false));
			
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<ApiResponse<AccessLog>> getById(@PathVariable Long id) {
	    AccessLog log = acessLog.getAdminById(id);
	    if (log == null) {
	        throw new ResourceNotFoundException("id not found");
	    }
	    return ResponseEntity.ok(new ApiResponse<>("id found", log, true));
	}

}

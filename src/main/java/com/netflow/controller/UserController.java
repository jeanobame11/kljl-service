package com.netflow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.netflow.service.UserService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/project")
@Tag(name = "User Controller", description = "Handles All Application User endpoints")
public class UserController {

	@Autowired
	private UserService userService;

	@Operation(summary = "Get User Details", description = "Retrieve user details by user ID")
	@GetMapping("/getUserById")
	public ResponseEntity<?> getUserDetails(@RequestParam(required = true) Integer userId) {
		try {
			return ResponseEntity.ok(userService.getUserById(userId));
		} catch (Exception e) {
			return ResponseEntity.status(500).body("Error retrieving user details: " + e.getMessage());
		}
	}

}

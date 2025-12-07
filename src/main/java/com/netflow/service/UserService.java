package com.netflow.service;

import org.springframework.stereotype.Service;

import com.netflow.data.dto.UserDTO;

@Service
public class UserService {
	
	public UserDTO getUserById(Integer userId) {
		UserDTO user1 = new UserDTO(1, "Karl Louis", "karllouis@gamil.com");
		UserDTO user2 = new UserDTO(1, "Jean-Laurent", "jean-laurent@gmail.com");

		if(userId ==1) {
			return user1;
		}else if(userId == 2) {
			return user2;
		}else{
			throw new IllegalArgumentException("Enter valid User Id");
		}
		
	}

}

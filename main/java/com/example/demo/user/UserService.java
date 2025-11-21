package com.example.demo.user;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	
	@Autowired
	private UserDAO userDAO;
	
	public List<UserDTO> list() throws Exception {
		return userDAO.list();
	}

	public int register(UserDTO userDTO) throws Exception {
		return userDAO.register(userDTO);
	}

	public UserDTO login(UserDTO userDTO) throws Exception {
		return userDAO.login(userDTO);
	}

}

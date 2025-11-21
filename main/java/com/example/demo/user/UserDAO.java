package com.example.demo.user;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.util.DBConnection;

@Repository
public class UserDAO {
	
	@Autowired
	private DBConnection connection;
	
	public List<UserDTO> list() throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "SELECT * FROM user";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		
		ResultSet rs = pstmt.executeQuery();
		
		List<UserDTO> userList = new ArrayList<>();
		while(rs.next()) {
			UserDTO userDTO = new UserDTO();
			
			userDTO.setId(rs.getString("id"));
			userDTO.setPw(rs.getString("pw"));
			userDTO.setName(rs.getString("name"));
			userDTO.setEmail(rs.getString("email"));
			userDTO.setBirth(rs.getObject("birth", LocalDate.class));
			
			userList.add(userDTO);
		}
		
		return userList;
	}

	public int register(UserDTO userDTO) throws Exception {
		
		Connection conn = connection.getConnection();
		
		String sql = "INSERT INTO user VALUES (?, ?, ?, ?, ?)";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		
		pstmt.setString(1, userDTO.getId());
		pstmt.setString(2, userDTO.getPw());
		pstmt.setString(3, userDTO.getName());
		pstmt.setString(4, userDTO.getEmail());
		pstmt.setDate(5, Date.valueOf(userDTO.getBirth()));
		
		int result = pstmt.executeUpdate();
		
		return result;
	}

	public UserDTO login(UserDTO userDTO) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "SELECT * FROM user WHERE id = ? AND pw = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, userDTO.getId());
		pstmt.setString(2, userDTO.getPw());
		
		ResultSet rs = pstmt.executeQuery();
		
		if (rs.next()) {
			userDTO.setName(rs.getString("name"));
			userDTO.setEmail(rs.getString("email"));
			userDTO.setBirth(rs.getObject("birth", LocalDate.class));
			
			return userDTO;
		}
		
		return null;
	}

}

package com.example.demo.util;

import java.sql.Connection;
import java.sql.DriverManager;

import org.springframework.stereotype.Component;

@Component
public class DBConnection {

	private String userName = "user01";
	private String password = "user01";
	private String url = "jdbc:mysql://54.180.152.71:3306/user01?serverTimezone=Asia/Seoul&characterEncoding=UTF-8";
	private String driver = "com.mysql.cj.jdbc.Driver";
	
	public Connection getConnection() throws Exception {
		// 1. Driver Loading
		Class.forName(driver);
		
		// 2. DB에 연결
		return DriverManager.getConnection(url, userName, password);
	}
}

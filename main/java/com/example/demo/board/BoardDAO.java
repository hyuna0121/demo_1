package com.example.demo.board;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.util.DBConnection;

@Repository
public class BoardDAO {
	
	@Autowired
	private DBConnection connection;
	
	public BoardDTO detail(BoardDTO boardDTO) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "SELECT * FROM board WHERE num = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setLong(1, boardDTO.getNum());
		
		ResultSet rs = pstmt.executeQuery();
		
		if (rs.next()) {
			boardDTO.setWriter(rs.getString("writer"));
			boardDTO.setTitle(rs.getString("title"));
			boardDTO.setContents(rs.getString("contents"));
			boardDTO.setDate(rs.getString("date"));
			boardDTO.setHit(rs.getLong("hit"));
			
			return boardDTO;
		}
		
		return null;
	}
	
	public List<BoardDTO> list() throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "SELECT * FROM board ORDER BY num DESC";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		
		ResultSet rs = pstmt.executeQuery();
		
		List<BoardDTO> ar = new ArrayList<>();
		while (rs.next()) {
			BoardDTO boardDTO = new BoardDTO();
			
			boardDTO.setNum(rs.getLong("num"));
			boardDTO.setWriter(rs.getString("writer"));
			boardDTO.setTitle(rs.getString("title"));
			boardDTO.setContents(rs.getString("contents"));
			boardDTO.setDate(rs.getString("date"));
			boardDTO.setHit(rs.getLong("hit"));
			
			ar.add(boardDTO);
		}
		
		return ar;
		
	}
	
	public int add(BoardDTO boardDTO) throws Exception {
		// 1. DB 연결
		Connection conn = connection.getConnection();
		
		// 2. Query 생성
		String sql = "INSERT INTO board VALUES(null, ?, ?, ?, now(), 0)";
		
		// 3. 미리전송
		PreparedStatement st = conn.prepareStatement(sql);
		
		// 4. ? 값 세팅
		st.setString(1, boardDTO.getTitle());
		st.setString(2, boardDTO.getWriter());
		st.setString(3, boardDTO.getContents());
		
		// 5. 최종 전송 및 결과 처리
		int result = st.executeUpdate();
		
		return result;
	}
	
	public int delete(BoardDTO boardDTO) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "DELETE FROM board WHERE num = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setLong(1, boardDTO.getNum());
		
		int result = pstmt.executeUpdate();
		
		return result;
	}

	public int update(BoardDTO boardDTO) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "UPDATE board SET title = ?, contents = ? WHERE num = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, boardDTO.getTitle());
		pstmt.setString(2, boardDTO.getContents());
		pstmt.setLong(3, boardDTO.getNum());
		
		int result = pstmt.executeUpdate();
		
		return result;
	}
	
}

package com.example.demo.pokemon;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.example.demo.util.DBConnection;

@Repository
public class PokemonDAO {
	
	@Autowired
	private DBConnection connection;

	public List<PokemonDTO> list() throws Exception {
		Connection conn =  connection.getConnection();
		
		String sql = "SELECT * FROM pokemon ORDER BY num";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		
		ResultSet rs = pstmt.executeQuery();
		
		List<PokemonDTO> pokemonList = new ArrayList<>();
		while (rs.next()) {
			PokemonDTO pokemon = new PokemonDTO();
			
			pokemon.setNum(rs.getLong("num"));
			pokemon.setName(rs.getString("name"));
			pokemon.setContent(rs.getString("content"));
			pokemon.setSkill(rs.getString("skill"));
			pokemon.setType(rs.getString("type"));
			pokemon.setWeight(rs.getDouble("weight"));
			
			pokemonList.add(pokemon);
		}
		
		return pokemonList;
	}

	public PokemonDTO detail(PokemonDTO pokemon) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "SELECT * FROM pokemon WHERE num = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setLong(1, pokemon.getNum());
		
		ResultSet rs = pstmt.executeQuery();
		
		if (rs.next()) {
			pokemon.setName(rs.getString("name"));
			pokemon.setContent(rs.getString("content"));
			pokemon.setSkill(rs.getString("skill"));
			pokemon.setType(rs.getString("type"));
			pokemon.setWeight(rs.getDouble("weight"));
			
			return pokemon;
		}
		
		return null;
	}

	public int add(PokemonDTO pokemon) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "INSERT INTO pokemon VALUE(?, ?, ?, ?, ?, ?)";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setLong(1, pokemon.getNum());
		pstmt.setString(2, pokemon.getName());
		pstmt.setString(3, pokemon.getContent());
		pstmt.setString(4, pokemon.getSkill());
		pstmt.setString(5, pokemon.getType());
		pstmt.setDouble(6, pokemon.getWeight());
		
		int result = pstmt.executeUpdate();
		
		return result;
	}

	public int update(PokemonDTO pokemon) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "UPDATE pokemon SET type = ?, name = ?, content = ?, skill = ?, weight = ? WHERE num = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setString(1, pokemon.getType());
		pstmt.setString(2, pokemon.getName());
		pstmt.setString(3, pokemon.getContent());
		pstmt.setString(4, pokemon.getSkill());
		pstmt.setDouble(5, pokemon.getWeight());
		pstmt.setLong(6, pokemon.getNum());
		
		int result = pstmt.executeUpdate();
		
		return result;
	}

	public int delete(PokemonDTO pokemon) throws Exception {
		Connection conn = connection.getConnection();
		
		String sql = "DELETE FROM pokemon WHERE num = ?";
		
		PreparedStatement pstmt = conn.prepareStatement(sql);
		pstmt.setLong(1, pokemon.getNum());
		
		int result = pstmt.executeUpdate();
		
		return result;
	}

}

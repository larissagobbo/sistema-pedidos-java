package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.ConexaoBanco;
import model.Produto;

public class ProdutoDAO {
	
public void inserir (Produto produto) {
	String sql = "INSERT INTO produto (nome, preco) VALUES (?, ?)";
	try (Connection conn = ConexaoBanco.getConexao();
			PreparedStatement ps = conn.prepareStatement(sql)) {
		
		ps.setString(1, produto.getNome());
		ps.setDouble(2, produto.getPreco());
		ps.executeUpdate();
		
	} catch (SQLException e) {
		throw new RuntimeException("Erro ao inserir produto: " + e.getMessage());
	}
		
}

public List <Produto> listarTodos(){
	String sql = "SELECT id, nome, preco FROM produto ORDER BY id";
	List<Produto> lista = new ArrayList<>();
	try (Connection conn = ConexaoBanco.getConexao();
		PreparedStatement ps = conn.prepareStatement(sql);
		ResultSet rs = ps.executeQuery()) {
		
		while (rs.next()) {
			lista.add(new Produto(rs.getInt("id"), rs.getString("nome"), rs.getDouble("preco")));
			
		}
	} catch (SQLException e) {
		throw new RuntimeException("Erro ao listar produtos: " + e.getMessage());
	}
	
	return lista;
}
	
	
	
	
}

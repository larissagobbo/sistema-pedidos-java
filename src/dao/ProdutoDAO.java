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

	public void inserir(Produto produto) {
		String sql = "INSERT INTO produto (nome, preco) VALUES (?, ?)";
		try (Connection conn = ConexaoBanco.getConexao(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, produto.getNome());
			ps.setDouble(2, produto.getPreco());
			ps.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao inserir produto: " + e.getMessage());
		}

	}

	public List<Produto> listarTodos() {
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

	public Produto buscarPorId(int id) {
		String sql = "SELECT id, nome, preco FROM produto WHERE id = ?";
		try (Connection conn = ConexaoBanco.getConexao(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setInt(1, id);
			try (ResultSet rs = ps.executeQuery()) {
				if (rs.next()) {
					return new Produto(rs.getInt("id"), rs.getString("nome"), rs.getDouble("preco"));

				}
			}
		} catch (SQLException e) {
			throw new RuntimeException("Erro ao buscar produto: " + e.getMessage());
		}
		return null;
	}

	public void atualizar(Produto produto) {
		String sql = "UPDATE produto SET nome = ?, preco = ? WHERE id =?";
		try (Connection conn = ConexaoBanco.getConexao(); PreparedStatement ps = conn.prepareStatement(sql)) {

			ps.setString(1, produto.getNome());
			ps.setDouble(2, produto.getPreco());
			ps.setInt(3, produto.getId());
			ps.executeUpdate();

		} catch (SQLException e) {
			throw new RuntimeException("Erro ao atualizar produto: " + e.getMessage());
		}
	}
	
	public void deletar(int id) {
		String sql = "DELETE FROM produto WHERE id = ?";
		try (Connection conn = ConexaoBanco.getConexao();
				PreparedStatement ps = conn.prepareStatement(sql)) {
			
			ps.setInt(1,  id);
			ps.executeUpdate();
			
		} catch (SQLException e) {
			throw new RuntimeException("Erro ao deletar produto: " + e.getMessage());
		}
		
	}
}

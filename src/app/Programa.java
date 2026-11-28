package app;

import dao.ProdutoDAO;
import model.Produto;

public class Programa {
	
	public static void main(String[]args) {
		ProdutoDAO dao = new ProdutoDAO();
		for (Produto p : dao.listarTodos()) {
			System.out.println(p);
		}
	}
}
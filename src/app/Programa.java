package app;

import dao.ProdutoDAO;

public class Programa {

    public static void main(String[] args) {
        ProdutoDAO dao = new ProdutoDAO();

        System.out.println("Antes: " + dao.buscarPorId(6));
        dao.deletar(6);
        System.out.println("Depois: " + dao.buscarPorId(6));
    }
}
package com.mycompany.atvddecommerce;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ListarProdutos {
    public static void main(String[] args) {
        ConexaoMySQL conexaoMySQL = new ConexaoMySQL();
 
        try (Connection conexao = conexaoMySQL.obterConexao();
             Statement stmt = conexao.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM produtos")) {
            
            System.out.println("Lista de Produtos:\n");

            while (rs.next()) {
                System.out.println(
                    "ID: " + rs.getInt("id") +
                    " | Nome: " + rs.getString("nome") +
                    " | Preço: R$ " + rs.getBigDecimal("preco") +
                    " | Estoque: " + rs.getInt("quantidade_estoque")
                );
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }
    }
}

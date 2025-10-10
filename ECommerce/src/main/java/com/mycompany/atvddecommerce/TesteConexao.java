package com.mycompany.atvddecommerce;

import java.sql.Connection;

public class TesteConexao
 {
    
    public static void main(String[] args) {
        ConexaoMySQL conexaoMySQL = new ConexaoMySQL();
        
        try {
            Connection conexao = conexaoMySQL.obterConexao();
            conexaoMySQL.fechaConexao(conexao);
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}

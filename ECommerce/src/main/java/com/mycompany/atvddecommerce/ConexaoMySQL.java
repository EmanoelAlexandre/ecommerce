package com.mycompany.atvddecommerce;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoMySQL implements ConexaoBD{
    private static final String BANCODEDADOS = "ecommerce";
    private static final String USUARIO = "root";
    private static final String SENHA = "root";

    private static final String URL = "jdbc:mysql://localhost:3306/" + BANCODEDADOS;

    @Override
    public Connection obterConexao() throws SQLException {
        // Carrega o driver JDBC do MySQL.
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do MySQL não encontrado.", e);
        }

        System.out.println("Conexão estabelecida com sucesso");
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
    @Override
    public void fechaConexao(Connection conexao) {
        try {
            if (conexao != null && !conexao.isClosed()) {
                conexao.close();
                System.out.println("Conexão fechada com sucesso!");
            }
        } catch (SQLException e) {
            System.out.println("Erro ao fechar conexão: " + e.getMessage());
        }
    }
}


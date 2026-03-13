package main;

import database.Conexao;
import java.sql.Connection;
import view.TelaPrincipal;

public class Main {

    public static void main(String[] args) {

        Connection conn = Conexao.conectar();

        if (conn != null) {
            System.out.println("Conectado ao banco!");
        }

        new TelaPrincipal().setVisible(true);

    }
}
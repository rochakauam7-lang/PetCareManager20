package main;

import database.Conexao;
import java.sql.Connection;

public class Main {

    public static void main(String[] args) {

        Connection conn = Conexao.conectar();

        if (conn != null) {

            System.out.println("Conectado ao banco MySQL com sucesso!");

        } else {

            System.out.println("Erro ao conectar no banco!");

        }

    }
}
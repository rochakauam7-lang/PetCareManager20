package view;

import dao.ClienteDAO;
import model.Cliente;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class TelaListarClientes extends javax.swing.JFrame {

    javax.swing.JTable tabela = new javax.swing.JTable();

    public TelaListarClientes() {

        setTitle("Lista de Clientes");

        DefaultTableModel modelo = new DefaultTableModel();

        modelo.addColumn("ID");
        modelo.addColumn("Nome");
        modelo.addColumn("Telefone");
        modelo.addColumn("Email");

        ClienteDAO dao = new ClienteDAO();
        List<Cliente> lista = dao.listar();

        for (Cliente c : lista) {

            modelo.addRow(new Object[]{
                    c.getId(),
                    c.getNome(),
                    c.getTelefone(),
                    c.getEmail()
            });
        }

        tabela.setModel(modelo);

        add(new javax.swing.JScrollPane(tabela));

        setSize(500,300);
    }
}
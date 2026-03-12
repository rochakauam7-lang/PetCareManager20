package view;

import dao.ClienteDAO;
import model.Cliente;

public class TelaCadastroCliente extends javax.swing.JFrame {

    javax.swing.JTextField txtNome = new javax.swing.JTextField(20);
    javax.swing.JTextField txtTelefone = new javax.swing.JTextField(20);
    javax.swing.JTextField txtEmail = new javax.swing.JTextField(20);

    public TelaCadastroCliente() {

        setTitle("Cadastro de Cliente");

        javax.swing.JButton btnSalvar = new javax.swing.JButton("Salvar");

        btnSalvar.addActionListener(e -> {

            Cliente cliente = new Cliente(
                    txtNome.getText(),
                    txtTelefone.getText(),
                    txtEmail.getText()
            );

            ClienteDAO dao = new ClienteDAO();
            dao.cadastrar(cliente);

            javax.swing.JOptionPane.showMessageDialog(null, "Cliente cadastrado!");

        });

        setLayout(new java.awt.GridLayout(4,2));

        add(new javax.swing.JLabel("Nome"));
        add(txtNome);

        add(new javax.swing.JLabel("Telefone"));
        add(txtTelefone);

        add(new javax.swing.JLabel("Email"));
        add(txtEmail);

        add(btnSalvar);

        setSize(300,200);
    }
}
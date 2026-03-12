package view;

public class TelaPrincipal extends javax.swing.JFrame {

    public TelaPrincipal() {
        initComponents();
    }

    private void initComponents() {

        javax.swing.JButton btnCadastrar = new javax.swing.JButton("Cadastrar Cliente");
        javax.swing.JButton btnListar = new javax.swing.JButton("Listar Clientes");

        btnCadastrar.addActionListener(e -> {
            new TelaCadastroCliente().setVisible(true);
        });

        btnListar.addActionListener(e -> {
            new TelaListarClientes().setVisible(true);
        });

        setLayout(new java.awt.FlowLayout());
        add(btnCadastrar);
        add(btnListar);

        setSize(300,200);
        setTitle("Sistema PetCare");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
    }
}
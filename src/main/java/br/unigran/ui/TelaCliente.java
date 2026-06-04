package br.unigran.ui;

import br.unigran.app.usecase.ClienteUC;
import br.unigran.domain.dto.ClienteDTO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

/**
 * Exemplo de UI desacoplada.
 * A tela conhece apenas o Caso de Uso e o DTO.
 */
public class TelaCliente extends JFrame {
    private final ClienteUC clienteUC;
    
    private JTextField txtNome = new JTextField(20);
    private JTextField txtCpf = new JTextField(20);
    private JTextField txtTelefone = new JTextField(20);
    private JButton btnSalvar = new JButton("Salvar Cliente");

    public TelaCliente(ClienteUC clienteUC) {
        this.clienteUC = clienteUC;
        setupUI();
    }

    private void setupUI() {
        setTitle("SistemaPv2 - Cadastro de Cliente");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Layout simples
        gbc.gridx = 0; gbc.gridy = 0; add(new JLabel("Nome:"), gbc);
        gbc.gridx = 1; add(txtNome, gbc);

        gbc.gridx = 0; gbc.gridy = 1; add(new JLabel("CPF:"), gbc);
        gbc.gridx = 1; add(txtCpf, gbc);

        gbc.gridx = 0; gbc.gridy = 2; add(new JLabel("Telefone:"), gbc);
        gbc.gridx = 1; add(txtTelefone, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        add(btnSalvar, gbc);

        // Ação do botão
        btnSalvar.addActionListener(this::executarSalvar);

        pack();
        setLocationRelativeTo(null);
    }

    private void executarSalvar(ActionEvent e) {
        try {
            // 1. Coleta dados da UI e monta o DTO
            ClienteDTO dto = new ClienteDTO();
            dto.setNome(txtNome.getText());
            dto.setCpf(txtCpf.getText());
            dto.setTelefone(txtTelefone.getText());

            // 2. Chama o Caso de Uso (Regra de Negócio)
            clienteUC.salvarCliente(dto);

            JOptionPane.showMessageDialog(this, "Cliente salvo com sucesso!");
            limparCampos();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Erro ao salvar: " + ex.getMessage(), 
                                        "Erro de Validação", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limparCampos() {
        txtNome.setText("");
        txtCpf.setText("");
        txtTelefone.setText("");
    }
}

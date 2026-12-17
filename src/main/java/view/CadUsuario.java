/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;
import controller.CUsuario;
import controller.CarregaTabela;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.Usuario;
/**
 *
 * @author Grupo
 */
public class CadUsuario extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadUsuario.class.getName());

    public ResultSet tab_usuario;

    /**
     * Creates new form CadUsuario
     */
    public CadUsuario(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarDados();
    }

    public void carregarDados() {
        CUsuario cu = new CUsuario();
        tab_usuario = cu.listar();

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableUsuario, tab_usuario);

        try {
            if (tab_usuario != null && tab_usuario.first()) {
                mostrarDados();
                ativaCampos();
            } else {
                limparCampos();
            }
        } catch (SQLException ex) {
            System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        verificarBotoesNavegacao();
    }

    public void mostrarDados() {
        try {
            txtCodigo.setText(tab_usuario.getInt("codusuario") + "");
            txtNome.setText(tab_usuario.getString("nomeusuario"));
            txtLogin.setText(tab_usuario.getString("login"));
            cmbPerfil.setSelectedItem(tab_usuario.getString("perfil"));
            txtSenha.setText("");
            int linha = tab_usuario.getRow() - 1;
            if (linha >= 0 && linha < jTableUsuario.getRowCount()) {
                jTableUsuario.setRowSelectionInterval(linha, linha);
            }
        } catch (SQLException ex) {
            System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void verificarBotoesNavegacao() {
        try {
            if (tab_usuario == null || (!tab_usuario.isFirst() && !tab_usuario.isLast() && tab_usuario.getRow() == 0)) {
                btnPrimeiro.setEnabled(false);
                btnAnterior.setEnabled(false);
                btnProximo.setEnabled(false);
                btnUltimo.setEnabled(false);
            } else {
                btnPrimeiro.setEnabled(!tab_usuario.isFirst());
                btnAnterior.setEnabled(!tab_usuario.isFirst());
                btnProximo.setEnabled(!tab_usuario.isLast());
                btnUltimo.setEnabled(!tab_usuario.isLast());
            }
        } catch (SQLException ex) {
            btnPrimeiro.setEnabled(false);
            btnAnterior.setEnabled(false);
            btnProximo.setEnabled(false);
            btnUltimo.setEnabled(false);
        }
    }

    public void limparCampos(){
        txtCodigo.setText("");
        txtNome.setText("");
        txtLogin.setText("");
        txtSenha.setText("");
        cmbPerfil.setSelectedIndex(0);
    }

    public void ativaCampos(){
        txtNome.setEditable(true);
        txtLogin.setEditable(true);
        txtSenha.setEditable(true);
    }

    // validação dos campos antes de salvar/editar
    public boolean validarCampos(boolean senhaObrigatoria){
        if (txtNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do usuário!", "Aviso", JOptionPane.WARNING_MESSAGE);
            txtNome.requestFocus();
            return false;
        }
        if (txtLogin.getText().trim().isEmpty() || txtLogin.getText().contains(" ")) {
            JOptionPane.showMessageDialog(this, "Informe o login (sem espaços)!", "Aviso", JOptionPane.WARNING_MESSAGE);
            txtLogin.requestFocus();
            return false;
        }
        String senha = new String(txtSenha.getPassword());
        if ((senhaObrigatoria || !senha.isEmpty()) && senha.length() < 4) {
            JOptionPane.showMessageDialog(this, "A senha deve ter pelo menos 4 caracteres!", "Aviso", JOptionPane.WARNING_MESSAGE);
            txtSenha.requestFocus();
            return false;
        }
        int cod = txtCodigo.getText().isEmpty() ? 0 : Integer.parseInt(txtCodigo.getText());
        CUsuario cu = new CUsuario();
        if (cu.loginExiste(txtLogin.getText().trim(), cod)) {
            JOptionPane.showMessageDialog(this, "Já existe um usuário com esse login!", "Aviso", JOptionPane.WARNING_MESSAGE);
            txtLogin.requestFocus();
            return false;
        }
        return true;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNome = new javax.swing.JLabel();
        txtNome = new javax.swing.JTextField();
        lblLogin = new javax.swing.JLabel();
        txtLogin = new javax.swing.JTextField();
        lblPerfil = new javax.swing.JLabel();
        cmbPerfil = new javax.swing.JComboBox<>();
        lblSenha = new javax.swing.JLabel();
        txtSenha = new javax.swing.JPasswordField();
        lblObs = new javax.swing.JLabel();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnApagar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableUsuario = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Usuário");

        lblTitulo.setText("CADASTRO DE USUÁRIO");
        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(51, 51, 255));

        lblCodigo.setText("Código:");

        txtCodigo.setEditable(false);

        lblNome.setText("Nome:");

        txtNome.setEditable(false);
        txtNome.setToolTipText("Nome do usuário");

        lblLogin.setText("Login:");

        txtLogin.setEditable(false);
        txtLogin.setToolTipText("Login para entrar no sistema");

        lblPerfil.setText("Perfil:");

        cmbPerfil.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "VENDEDOR", "ADMINISTRADOR" }));
        cmbPerfil.setToolTipText("ADMINISTRADOR tem acesso a tudo, VENDEDOR só a clientes, vendas e relatórios");

        lblSenha.setText("Senha:");

        txtSenha.setEditable(false);
        txtSenha.setToolTipText("Ao editar, deixe em branco para não mudar a senha");

        lblObs.setText("(ao editar, deixe em branco para manter a senha)");
        lblObs.setFont(new java.awt.Font("Segoe UI", 2, 11)); // NOI18N

        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/primeiro.png"))); // NOI18N
        btnPrimeiro.setToolTipText("Primeiro Registro");
        btnPrimeiro.addActionListener(this::btnPrimeiroActionPerformed);

        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/anterior.png"))); // NOI18N
        btnAnterior.setToolTipText("Registro Anterior");
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);

        btnProximo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/proximo.png"))); // NOI18N
        btnProximo.setToolTipText("Próximo Registro");
        btnProximo.addActionListener(this::btnProximoActionPerformed);

        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ultimo.png"))); // NOI18N
        btnUltimo.setToolTipText("Último Registro");
        btnUltimo.addActionListener(this::btnUltimoActionPerformed);

        btnNovo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/novo.png"))); // NOI18N
        btnNovo.setText("Novo");
        btnNovo.setToolTipText("Novo Usuário");
        btnNovo.addActionListener(this::btnNovoActionPerformed);

        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/salvar.png"))); // NOI18N
        btnSalvar.setText("Salvar");
        btnSalvar.setToolTipText("Salvar Usuário");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/editar.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setToolTipText("Editar Usuário");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnApagar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnApagar.setText("Excluir");
        btnApagar.setToolTipText("Excluir Usuário");
        btnApagar.addActionListener(this::btnApagarActionPerformed);

        jTableUsuario.setModel(new javax.swing.table.DefaultTableModel(
                    new Object [][] {

                    },
                    new String [] {
                        "Código", "Nome", "Login", "Perfil"
                    }
                ) {
                    boolean[] canEdit = new boolean [] {
                        false, false, false, false
                    };

                    public boolean isCellEditable(int rowIndex, int columnIndex) {
                        return canEdit [columnIndex];
                    }
                });
        jTableUsuario.addMouseListener(new java.awt.event.MouseAdapter() {
                    public void mouseClicked(java.awt.event.MouseEvent evt) {
                        jTableUsuarioMouseClicked(evt);
                    }
                });
        jScrollPane1.setViewportView(jTableUsuario);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(60, 60, 60)
                        .addComponent(lblTitulo))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblNome, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(20, 20, 20)
                        .addComponent(lblPerfil)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 70, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(10, 10, 10)
                        .addComponent(lblObs))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPrimeiro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAnterior)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnProximo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUltimo))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnNovo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnApagar))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 480, Short.MAX_VALUE)))
                .addContainerGap(20, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTitulo))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNome)
                    .addComponent(txtNome, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblLogin)
                    .addComponent(txtLogin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblPerfil)
                    .addComponent(cmbPerfil, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblSenha)
                    .addComponent(txtSenha, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblObs))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrimeiro)
                    .addComponent(btnAnterior)
                    .addComponent(btnProximo)
                    .addComponent(btnUltimo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnNovo)
                    .addComponent(btnSalvar)
                    .addComponent(btnEditar)
                    .addComponent(btnApagar))
                .addGap(15, 15, 15)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(15, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        try {
            if (tab_usuario != null && tab_usuario.first()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        try {
            if (tab_usuario != null && !tab_usuario.isFirst() && tab_usuario.previous()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        try {
            if (tab_usuario != null && !tab_usuario.isLast() && tab_usuario.next()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        try {
            if (tab_usuario != null && tab_usuario.last()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        // TODO add your handling code here:
        limparCampos();
        ativaCampos();
        txtNome.requestFocus();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        // TODO add your handling code here:
        // se já tem código na tela, o registro já existe: atualiza em vez de criar outro
        if (!txtCodigo.getText().trim().isEmpty()) {
            btnEditarActionPerformed(evt);
            return;
        }
        if (!validarCampos(true)) {
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Salvar este usuário?",
                "Confirmar Salvar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            Usuario usuario = new Usuario();
            usuario.setNomeusuario(txtNome.getText().trim());
            usuario.setLogin(txtLogin.getText().trim());
            usuario.setSenha(new String(txtSenha.getPassword()));
            usuario.setPerfil(cmbPerfil.getSelectedItem().toString());

            CUsuario cu = new CUsuario();
            cu.inserir(usuario);

            carregarDados();
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        // TODO add your handling code here:
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!validarCampos(false)) {
            return;
        }

        int cod = Integer.parseInt(txtCodigo.getText());
        // o usuario logado não pode tirar o próprio perfil de administrador
        if (Login.usuarioLogado != null && Login.usuarioLogado.getCodusuario() == cod
                && !cmbPerfil.getSelectedItem().toString().equals(Login.usuarioLogado.getPerfil())) {
            JOptionPane.showMessageDialog(this, "Você não pode mudar o perfil do usuário que está logado!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Editar este usuário?",
                "Confirmar Edição",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            Usuario usuario = new Usuario();
            usuario.setCodusuario(cod);
            usuario.setNomeusuario(txtNome.getText().trim());
            usuario.setLogin(txtLogin.getText().trim());
            usuario.setSenha(new String(txtSenha.getPassword()));
            usuario.setPerfil(cmbPerfil.getSelectedItem().toString());

            CUsuario cu = new CUsuario();
            cu.editar(usuario);

            carregarDados();
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnApagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApagarActionPerformed
        // TODO add your handling code here:
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um usuário para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int cod = Integer.parseInt(txtCodigo.getText());
        if (Login.usuarioLogado != null && Login.usuarioLogado.getCodusuario() == cod) {
            JOptionPane.showMessageDialog(this, "Você não pode excluir o usuário que está logado!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Excluir este usuário?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            CUsuario cu = new CUsuario();
            if (!cu.remover(cod)) {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir este registro.\nEle está sendo usado em outro cadastro. Altere ou exclua primeiro o que usa ele.", "Não foi possível excluir", JOptionPane.ERROR_MESSAGE);
            }

            carregarDados();
        }
    }//GEN-LAST:event_btnApagarActionPerformed

    private void jTableUsuarioMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableUsuarioMouseClicked
        // TODO add your handling code here:
        int linha = jTableUsuario.getSelectedRow();
        if (linha >= 0 && tab_usuario != null) {
            try {
                if (tab_usuario.absolute(linha + 1)) {
                    mostrarDados();
                    ativaCampos();
                    verificarBotoesNavegacao();
                }
            } catch (SQLException ex) {
                System.getLogger(CadUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jTableUsuarioMouseClicked

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Conecta ao banco (necessário para executar o formulário isoladamente) */
        conexao.ConectaBanco.conectaPostgreSQL();

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                CadUsuario dialog = new CadUsuario(new javax.swing.JFrame(), true);
                dialog.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        System.exit(0);
                    }
                });
                dialog.setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnApagar;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JComboBox<String> cmbPerfil;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableUsuario;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblLogin;
    private javax.swing.JLabel lblNome;
    private javax.swing.JLabel lblObs;
    private javax.swing.JLabel lblPerfil;
    private javax.swing.JLabel lblSenha;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtLogin;
    private javax.swing.JTextField txtNome;
    private javax.swing.JPasswordField txtSenha;
    // End of variables declaration//GEN-END:variables
}

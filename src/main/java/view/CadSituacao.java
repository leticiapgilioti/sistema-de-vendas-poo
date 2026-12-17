/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import controller.CSituacao;
import controller.CarregaTabela;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import model.Situacao;

/**
 *
 * @author Estremote
 */
public class CadSituacao extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadSituacao.class.getName());

    public ResultSet tab_situacao;
    public PreparedStatement ps;

    public CadSituacao(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarDados();
    }

    public void carregarDados() {
        CSituacao csituacao = new CSituacao();
        tab_situacao = csituacao.listar();

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableSituacao, tab_situacao);

        try {
            if (tab_situacao != null && tab_situacao.first()) {
                mostrarDados();
                ativaCampos();
            } else {
                limparCampos();
            }
        } catch (SQLException ex) {
            System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        verificarBotoesNavegacao();
    }

    public void mostrarDados() {
        try {
            txtCodigo.setText(tab_situacao.getInt("codsituacao") + "");
            txtSituacao.setText(tab_situacao.getString("nomesituacao"));
            int linha = tab_situacao.getRow() - 1;
            if (linha >= 0 && linha < jTableSituacao.getRowCount()) {
                jTableSituacao.setRowSelectionInterval(linha, linha);
            }
        } catch (SQLException ex) {
            System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void verificarBotoesNavegacao() {
        try {
            if (tab_situacao == null || (!tab_situacao.isFirst() && !tab_situacao.isLast() && tab_situacao.getRow() == 0)) {
                btnPrimeiro.setEnabled(false);
                btnAnterior.setEnabled(false);
                btnProximo.setEnabled(false);
                btnUltimo.setEnabled(false);
            } else {
                btnPrimeiro.setEnabled(!tab_situacao.isFirst());
                btnAnterior.setEnabled(!tab_situacao.isFirst());
                btnProximo.setEnabled(!tab_situacao.isLast());
                btnUltimo.setEnabled(!tab_situacao.isLast());
            }
        } catch (SQLException ex) {
            btnPrimeiro.setEnabled(false);
            btnAnterior.setEnabled(false);
            btnProximo.setEnabled(false);
            btnUltimo.setEnabled(false);
        }
    }

    public void limparCampos() {
        txtCodigo.setText("");
        txtSituacao.setText("");
    }

    public void ativaCampos() {
        txtSituacao.setEditable(true);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblSituacao = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNomeSituacao = new javax.swing.JLabel();
        txtSituacao = new javax.swing.JTextField();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnApagar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableSituacao = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Situação da Parcela");

        lblSituacao.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblSituacao.setForeground(new java.awt.Color(51, 51, 255));
        lblSituacao.setText("CADASTRO DE SITUAÇÃO");

        lblCodigo.setText("Código:");

        txtCodigo.setEditable(false);

        lblNomeSituacao.setText("Nome da Situação:");

        txtSituacao.setEditable(false);
        txtSituacao.setToolTipText("Ex.: ABERTA, PAGA, CANCELADA");

        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/primeiro.png"))); // NOI18N
        btnPrimeiro.setText("");
        btnPrimeiro.setToolTipText("Primeiro Registro");
        btnPrimeiro.addActionListener(this::btnPrimeiroActionPerformed);

        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/anterior.png"))); // NOI18N
        btnAnterior.setText("");
        btnAnterior.setToolTipText("Registro Anterior");
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);

        btnProximo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/proximo.png"))); // NOI18N
        btnProximo.setText("");
        btnProximo.setToolTipText("Próximo Registro");
        btnProximo.addActionListener(this::btnProximoActionPerformed);

        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ultimo.png"))); // NOI18N
        btnUltimo.setText("");
        btnUltimo.setToolTipText("Último Registro");
        btnUltimo.addActionListener(this::btnUltimoActionPerformed);

        btnNovo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/novo.png"))); // NOI18N
        btnNovo.setText("Novo");
        btnNovo.setToolTipText("Novo Registro");
        btnNovo.addActionListener(this::btnNovoActionPerformed);

        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/salvar.png"))); // NOI18N
        btnSalvar.setText("Salvar");
        btnSalvar.setToolTipText("Salvar Registro");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/editar.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setToolTipText("Editar Registro");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnApagar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnApagar.setText("Excluir");
        btnApagar.setToolTipText("Apagar Registro");
        btnApagar.addActionListener(this::btnApagarActionPerformed);

        jTableSituacao.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome da Situação"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableSituacao.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableSituacaoMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableSituacao);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCodigo)
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNomeSituacao)
                            .addComponent(txtSituacao)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnPrimeiro)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnAnterior)
                        .addGap(12, 12, 12)
                        .addComponent(btnProximo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnUltimo)
                        .addGap(40, 40, 40)
                        .addComponent(btnNovo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalvar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEditar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnApagar))
                    .addComponent(jScrollPane1))
                .addContainerGap(28, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblSituacao)
                .addGap(140, 140, 140))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addComponent(lblSituacao)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(lblNomeSituacao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSituacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(28, 28, 28)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPrimeiro)
                    .addComponent(btnAnterior)
                    .addComponent(btnProximo)
                    .addComponent(btnUltimo)
                    .addComponent(btnNovo)
                    .addComponent(btnSalvar)
                    .addComponent(btnEditar)
                    .addComponent(btnApagar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        limparCampos();
        ativaCampos();
        txtSituacao.requestFocus();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        // se já tem código na tela, o registro já existe: atualiza em vez de criar outro
        if (!txtCodigo.getText().trim().isEmpty()) {
            btnEditarActionPerformed(evt);
            return;
        }
        if (txtSituacao.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome da situação!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Salvar este registro?",
                "Confirmar Salvar",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            Situacao situacao = new Situacao();
            situacao.setNomesituacao(txtSituacao.getText().trim());
            CSituacao cs = new CSituacao();
            cs.inserir(situacao);
            carregarDados();
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um registro para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Editar este registro?",
                "Confirmar Edição",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            Situacao situacao = new Situacao(
                    Integer.parseInt(txtCodigo.getText().trim()),
                    txtSituacao.getText().trim()
            );
            CSituacao cs = new CSituacao();
            cs.editar(situacao);
            carregarDados();
        }
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnApagarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnApagarActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um registro para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Excluir este registro?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int valor = Integer.parseInt(txtCodigo.getText().trim());
            CSituacao cs = new CSituacao();
            if (!cs.remover(valor)) {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir este registro.\nEle está sendo usado em outro cadastro. Altere ou exclua primeiro o que usa ele.", "Não foi possível excluir", JOptionPane.ERROR_MESSAGE);
            }
            carregarDados();
        }
    }//GEN-LAST:event_btnApagarActionPerformed

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        try {
            if (tab_situacao != null && tab_situacao.first()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        try {
            if (tab_situacao != null && !tab_situacao.isFirst() && tab_situacao.previous()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        try {
            if (tab_situacao != null && !tab_situacao.isLast() && tab_situacao.next()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        try {
            if (tab_situacao != null && tab_situacao.last()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void jTableSituacaoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableSituacaoMouseClicked
        int linha = jTableSituacao.getSelectedRow();
        if (linha >= 0 && tab_situacao != null) {
            try {
                if (tab_situacao.absolute(linha + 1)) {
                    mostrarDados();
                    ativaCampos();
                    verificarBotoesNavegacao();
                }
            } catch (SQLException ex) {
                System.getLogger(CadSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jTableSituacaoMouseClicked

    public static void main(String args[]) {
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

        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                CadSituacao dialog = new CadSituacao(new javax.swing.JFrame(), true);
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
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableSituacao;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblNomeSituacao;
    private javax.swing.JLabel lblSituacao;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtSituacao;
    // End of variables declaration//GEN-END:variables
}


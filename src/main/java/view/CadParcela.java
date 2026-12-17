/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import controller.CParcela;
import controller.CSituacao;
import controller.CVenda;
import controller.CarregaTabela;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Parcela;
import model.Situacao;
import model.Venda;

/**
 *
 * @author Estremote
 */
public class CadParcela extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadParcela.class.getName());
    private static final DateTimeFormatter FMT_BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ResultSet tab_parcela;
    private final List<Situacao> listaSituacao = new ArrayList<>();
    private int codVendaAtual = 0;
    private double totalVendaAtual = 0.0;

    public CadParcela(java.awt.Frame parent, boolean modal) {
        this(parent, modal, 0, "", 0.0);
    }

    public CadParcela(java.awt.Frame parent, boolean modal, int codVenda, String nomeCliente, double totalVenda) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        this.codVendaAtual = codVenda;
        this.totalVendaAtual = totalVenda;

        txtPrimeiroVencimento.setText(LocalDate.now().plusDays(30).format(FMT_BR));
        carregarSituacoes();

        if (codVenda > 0) {
            txtCodVenda.setText(codVenda + "");
            txtCliente.setText(nomeCliente);
            if (totalVenda <= 0) {
                this.totalVendaAtual = new CVenda().calcularTotalVenda(codVenda);
            }
            txtTotalVenda.setText(String.format("%.2f", this.totalVendaAtual).replace(",", "."));
            carregarParcelasDaVenda();
        }
    }

    public void carregarSituacoes() {
        try {
            CSituacao cs = new CSituacao();
            cs.garantirSituacoesPadrao();

            cbSituacao.removeAllItems();
            listaSituacao.clear();
            ResultSet rs = cs.listar();
            while (rs != null && rs.next()) {
                Situacao s = new Situacao(rs.getInt("codsituacao"), rs.getString("nomesituacao"));
                listaSituacao.add(s);
                cbSituacao.addItem(s.getNomesituacao());
            }
        } catch (SQLException ex) {
            System.getLogger(CadParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void carregarParcelasDaVenda() {
        if (codVendaAtual <= 0) {
            return;
        }
        CParcela cparcela = new CParcela();
        tab_parcela = cparcela.listarPorVenda(codVendaAtual);

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableParcelas, tab_parcela);

        try {
            if (tab_parcela != null && tab_parcela.first()) {
                mostrarDadosParcela();
            } else {
                txtCodParcela.setText("");
                txtValorParcela.setText("");
                txtDataVencimento.setText("");
            }
        } catch (SQLException ex) {
            System.getLogger(CadParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void mostrarDadosParcela() {
        try {
            txtCodParcela.setText(tab_parcela.getInt("codparcela") + "");
            txtValorParcela.setText(String.format("%.2f", tab_parcela.getDouble("valorparcela")).replace(",", "."));
            Date dt = tab_parcela.getDate("datavencimento");
            if (dt != null) {
                txtDataVencimento.setText(dt.toLocalDate().format(FMT_BR));
            }
            int codSit = tab_parcela.getInt("codsituacaofk");
            for (int i = 0; i < listaSituacao.size(); i++) {
                if (listaSituacao.get(i).getCodsituacao() == codSit) {
                    cbSituacao.setSelectedIndex(i);
                    break;
                }
            }
        } catch (SQLException ex) {
            System.getLogger(CadParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    private LocalDate converterData(String texto) {
        String limpo = texto.trim();
        try {
            if (limpo.contains("/")) {
                return LocalDate.parse(limpo, FMT_BR);
            } else {
                return LocalDate.parse(limpo);
            }
        } catch (DateTimeParseException ex) {
            return null;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblCodVenda = new javax.swing.JLabel();
        txtCodVenda = new javax.swing.JTextField();
        lblCliente = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        lblTotalVenda = new javax.swing.JLabel();
        txtTotalVenda = new javax.swing.JTextField();
        lblQtdParcelas = new javax.swing.JLabel();
        txtQtdParcelas = new javax.swing.JTextField();
        lblPrimeiroVencimento = new javax.swing.JLabel();
        txtPrimeiroVencimento = new javax.swing.JTextField();
        lblIntervaloDias = new javax.swing.JLabel();
        txtIntervaloDias = new javax.swing.JTextField();
        lblSituacao = new javax.swing.JLabel();
        cbSituacao = new javax.swing.JComboBox<>();
        btnCadSituacao = new javax.swing.JButton();
        btnGerarParcelas = new javax.swing.JButton();
        lblCodParcela = new javax.swing.JLabel();
        txtCodParcela = new javax.swing.JTextField();
        lblValorParcela = new javax.swing.JLabel();
        txtValorParcela = new javax.swing.JTextField();
        lblDataVencimento = new javax.swing.JLabel();
        txtDataVencimento = new javax.swing.JTextField();
        btnEditarParcela = new javax.swing.JButton();
        btnExcluirParcela = new javax.swing.JButton();
        btnFechar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableParcelas = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Finalizar Venda e Parcelamento");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 22)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(51, 51, 255));
        lblTitulo.setText("FINALIZAR VENDA / PARCELAMENTO");

        lblCodVenda.setText("Cód. Venda:");

        txtCodVenda.setEditable(false);

        lblCliente.setText("Cliente:");

        txtCliente.setEditable(false);

        lblTotalVenda.setText("Total da Venda (R$):");

        txtTotalVenda.setEditable(false);
        txtTotalVenda.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtTotalVenda.setForeground(new java.awt.Color(0, 0, 255));

        lblQtdParcelas.setText("Nº de Parcelas:");

        txtQtdParcelas.setText("1");

        lblPrimeiroVencimento.setText("1º Vencimento (dd/mm/aaaa):");

        lblIntervaloDias.setText("Intervalo (dias):");

        txtIntervaloDias.setText("30");

        lblSituacao.setText("Situação:");

        btnCadSituacao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadSituacao.setText("");
        btnCadSituacao.setToolTipText("Cadastrar Situação");
        btnCadSituacao.addActionListener(this::btnCadSituacaoActionPerformed);

        btnGerarParcelas.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnGerarParcelas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ok.png"))); // NOI18N
        btnGerarParcelas.setText("Finalizar e Gerar Parcelas");
        btnGerarParcelas.addActionListener(this::btnGerarParcelasActionPerformed);

        lblCodParcela.setText("Cód. Parcela:");

        txtCodParcela.setEditable(false);

        lblValorParcela.setText("Valor Parcela:");

        lblDataVencimento.setText("Vencimento:");

        btnEditarParcela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/editar.png"))); // NOI18N
        btnEditarParcela.setText("Editar Parcela / Atualizar Situação");
        btnEditarParcela.addActionListener(this::btnEditarParcelaActionPerformed);

        btnExcluirParcela.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnExcluirParcela.setText("Excluir Parcela");
        btnExcluirParcela.addActionListener(this::btnExcluirParcelaActionPerformed);

        btnFechar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/fechar.png"))); // NOI18N
        btnFechar.setText("Concluir");
        btnFechar.addActionListener(this::btnFecharActionPerformed);

        jTableParcelas.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cód. Parcela", "Valor da Parcela (R$)", "Data de Vencimento", "Situação"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableParcelas.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableParcelasMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableParcelas);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCodVenda)
                            .addComponent(txtCodVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCliente)
                            .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalVenda)
                            .addComponent(txtTotalVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 170, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblQtdParcelas)
                            .addComponent(txtQtdParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblPrimeiroVencimento)
                            .addComponent(txtPrimeiroVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblIntervaloDias)
                            .addComponent(txtIntervaloDias, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSituacao)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbSituacao, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadSituacao))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnGerarParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCodParcela)
                            .addComponent(txtCodParcela, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblValorParcela)
                            .addComponent(txtValorParcela, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDataVencimento)
                            .addComponent(txtDataVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnEditarParcela)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnExcluirParcela)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFechar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(140, 140, 140))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodVenda)
                    .addComponent(lblCliente)
                    .addComponent(lblTotalVenda))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblQtdParcelas)
                    .addComponent(lblPrimeiroVencimento)
                    .addComponent(lblIntervaloDias)
                    .addComponent(lblSituacao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtQtdParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtPrimeiroVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtIntervaloDias, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbSituacao, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadSituacao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                    .addComponent(btnGerarParcelas, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lblCodParcela)
                            .addComponent(lblValorParcela)
                            .addComponent(lblDataVencimento))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(txtCodParcela, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtValorParcela, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(txtDataVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnEditarParcela)
                    .addComponent(btnExcluirParcela)
                    .addComponent(btnFechar))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadSituacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadSituacaoActionPerformed
        CadSituacao cadSituacao = new CadSituacao(null, true);
        cadSituacao.setVisible(true);
        carregarSituacoes();
    }//GEN-LAST:event_btnCadSituacaoActionPerformed

    private void btnGerarParcelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGerarParcelasActionPerformed
        if (codVendaAtual <= 0) {
            JOptionPane.showMessageDialog(this, "Nenhuma venda selecionada para parcelar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (totalVendaAtual <= 0) {
            JOptionPane.showMessageDialog(this, "A venda não possui valor total para ser parcelado!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (listaSituacao.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cadastre ao menos uma Situação antes de gerar parcelas!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int qtdParcelas;
        int intervaloDias;
        try {
            qtdParcelas = Integer.parseInt(txtQtdParcelas.getText().trim());
            intervaloDias = Integer.parseInt(txtIntervaloDias.getText().trim());
            if (qtdParcelas <= 0 || intervaloDias < 0) {
                JOptionPane.showMessageDialog(this, "Informe uma quantidade de parcelas maior que zero!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantidade de parcelas e intervalo devem ser números inteiros!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        LocalDate dataPrimeiroVenc = converterData(txtPrimeiroVencimento.getText());
        if (dataPrimeiroVenc == null) {
            JOptionPane.showMessageDialog(this, "Data do 1º vencimento inválida! Use o formato dd/mm/aaaa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CParcela cparcela = new CParcela();
        String msgConfirmacao = cparcela.possuiParcelas(codVendaAtual)
                ? "Esta venda já possui parcelas geradas. Deseja substituir pelo novo parcelamento em " + qtdParcelas + "x?"
                : "Deseja finalizar a venda e gerar " + qtdParcelas + " parcela(s)?";

        int resposta = JOptionPane.showConfirmDialog(
                this,
                msgConfirmacao,
                "Confirmar Parcelamento",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int codSituacao = listaSituacao.get(cbSituacao.getSelectedIndex()).getCodsituacao();
            if (cparcela.gerarParcelas(codVendaAtual, totalVendaAtual, qtdParcelas, codSituacao, dataPrimeiroVenc, intervaloDias)) {
                carregarParcelasDaVenda();
                JOptionPane.showMessageDialog(this, "Venda finalizada e parcelada com sucesso em " + qtdParcelas + "x!", "Parcelamento Concluído", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnGerarParcelasActionPerformed

    private void btnEditarParcelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarParcelaActionPerformed
        if (txtCodParcela.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma parcela na tabela para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        double valorParcela;
        try {
            valorParcela = Double.parseDouble(txtValorParcela.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Valor da parcela inválido!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        LocalDate dtVenc = converterData(txtDataVencimento.getText());
        if (dtVenc == null) {
            JOptionPane.showMessageDialog(this, "Data de vencimento inválida! Use dd/mm/aaaa.", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Editar esta parcela?",
                "Confirmar Edição",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            Parcela p = new Parcela();
            p.setCodparcela(Integer.parseInt(txtCodParcela.getText().trim()));
            p.setValorparcela(valorParcela);
            p.setDatavencimento(Date.valueOf(dtVenc));
            p.setSituacao(listaSituacao.get(cbSituacao.getSelectedIndex()));
            Venda v = new Venda();
            v.setCodvenda(codVendaAtual);
            p.setVenda(v);

            new CParcela().editar(p);
            carregarParcelasDaVenda();
        }
    }//GEN-LAST:event_btnEditarParcelaActionPerformed

    private void btnExcluirParcelaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirParcelaActionPerformed
        if (txtCodParcela.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma parcela na tabela para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Excluir esta parcela?",
                "Confirmar Exclusão",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int codParc = Integer.parseInt(txtCodParcela.getText().trim());
            new CParcela().remover(codParc);
            carregarParcelasDaVenda();
        }
    }//GEN-LAST:event_btnExcluirParcelaActionPerformed

    private void btnFecharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFecharActionPerformed
        dispose();
    }//GEN-LAST:event_btnFecharActionPerformed

    private void jTableParcelasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableParcelasMouseClicked
        int linha = jTableParcelas.getSelectedRow();
        if (linha >= 0 && tab_parcela != null) {
            try {
                if (tab_parcela.absolute(linha + 1)) {
                    mostrarDadosParcela();
                }
            } catch (SQLException ex) {
                System.getLogger(CadParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jTableParcelasMouseClicked

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCadSituacao;
    private javax.swing.JButton btnEditarParcela;
    private javax.swing.JButton btnExcluirParcela;
    private javax.swing.JButton btnFechar;
    private javax.swing.JButton btnGerarParcelas;
    private javax.swing.JComboBox<String> cbSituacao;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableParcelas;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblCodParcela;
    private javax.swing.JLabel lblCodVenda;
    private javax.swing.JLabel lblDataVencimento;
    private javax.swing.JLabel lblIntervaloDias;
    private javax.swing.JLabel lblPrimeiroVencimento;
    private javax.swing.JLabel lblQtdParcelas;
    private javax.swing.JLabel lblSituacao;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalVenda;
    private javax.swing.JLabel lblValorParcela;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtCodParcela;
    private javax.swing.JTextField txtCodVenda;
    private javax.swing.JTextField txtDataVencimento;
    private javax.swing.JTextField txtIntervaloDias;
    private javax.swing.JTextField txtPrimeiroVencimento;
    private javax.swing.JTextField txtQtdParcelas;
    private javax.swing.JTextField txtTotalVenda;
    private javax.swing.JTextField txtValorParcela;
    // End of variables declaration//GEN-END:variables
}


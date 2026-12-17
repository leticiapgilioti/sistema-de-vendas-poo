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
import javax.swing.table.DefaultTableModel;
import model.Parcela;
import model.Situacao;

/**
 *
 * @author Estremote
 */
public class CadBaixaParcela extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadBaixaParcela.class.getName());
    private static final DateTimeFormatter FMT_BR = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public ResultSet tab_parcela;

    private static class VendaInfo {
        int codvenda;
        String nomeCliente;
        String dataVenda;
        double totalVenda;

        public VendaInfo(int codvenda, String nomeCliente, String dataVenda, double totalVenda) {
            this.codvenda = codvenda;
            this.nomeCliente = nomeCliente;
            this.dataVenda = dataVenda;
            this.totalVenda = totalVenda;
        }

        @Override
        public String toString() {
            return "Venda #" + codvenda + " - " + nomeCliente + " (" + dataVenda + ") - R$ " + String.format("%.2f", totalVenda);
        }
    }

    private final List<VendaInfo> listaVendas = new ArrayList<>();
    private final List<Situacao> listaSituacoes = new ArrayList<>();
    private boolean carregandoVendas = false;

    public CadBaixaParcela(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarSituacoes();
        carregarListaVendas();
    }

    public CadBaixaParcela(java.awt.Frame parent, boolean modal, int codVendaPreSelecionada) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarSituacoes();
        carregarListaVendas();
        selecionarVendaPorCodigo(codVendaPreSelecionada);
    }

    public void carregarSituacoes() {
        try {
            CSituacao cs = new CSituacao();
            cs.garantirSituacoesPadrao();
            cbSituacoes.removeAllItems();
            listaSituacoes.clear();
            ResultSet rs = cs.listar();
            while (rs != null && rs.next()) {
                Situacao s = new Situacao(rs.getInt("codsituacao"), rs.getString("nomesituacao"));
                listaSituacoes.add(s);
                cbSituacoes.addItem(s.getNomesituacao());
            }
        } catch (SQLException ex) {
            System.getLogger(CadBaixaParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void carregarListaVendas() {
        carregandoVendas = true;
        listaVendas.clear();
        cbVendas.removeAllItems();
        try {
            CVenda cv = new CVenda();
            ResultSet rsVendas = cv.listarVendas();
            while (rsVendas != null && rsVendas.next()) {
                int cod = rsVendas.getInt("codvenda");
                String cli = rsVendas.getString("nomecliente");
                if (cli == null) {
                    cli = "Cliente não identificado";
                }
                Date dt = rsVendas.getDate("datavenda");
                String dtStr = dt != null ? dt.toLocalDate().format(FMT_BR) : "";
                double tot = cv.calcularTotalVenda(cod);

                VendaInfo vi = new VendaInfo(cod, cli, dtStr, tot);
                listaVendas.add(vi);
                cbVendas.addItem(vi.toString());
            }
        } catch (SQLException ex) {
            System.getLogger(CadBaixaParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            carregandoVendas = false;
        }

        if (!listaVendas.isEmpty()) {
            cbVendas.setSelectedIndex(0);
            atualizarVendaSelecionada();
        } else {
            limparDadosVenda();
        }
    }

    public void selecionarVendaPorCodigo(int codVenda) {
        for (int i = 0; i < listaVendas.size(); i++) {
            if (listaVendas.get(i).codvenda == codVenda) {
                cbVendas.setSelectedIndex(i);
                atualizarVendaSelecionada();
                break;
            }
        }
    }

    public void atualizarVendaSelecionada() {
        int idx = cbVendas.getSelectedIndex();
        if (idx < 0 || idx >= listaVendas.size()) {
            limparDadosVenda();
            return;
        }
        VendaInfo vi = listaVendas.get(idx);
        txtCodVenda.setText(vi.codvenda + "");
        txtCliente.setText(vi.nomeCliente);
        txtDataVenda.setText(vi.dataVenda);

        CParcela cp = new CParcela();
        double totalVenda = new CVenda().calcularTotalVenda(vi.codvenda);
        double totalPago = cp.calcularTotalPago(vi.codvenda);
        double totalAberto = cp.calcularTotalAberto(vi.codvenda);

        txtTotalVenda.setText(String.format("R$ %.2f", totalVenda));
        txtTotalPago.setText(String.format("R$ %.2f", totalPago));
        txtTotalAberto.setText(String.format("R$ %.2f", totalAberto));

        carregarParcelasDaVenda(vi.codvenda);
        verificarBotoesNavegacao();
    }

    public void carregarParcelasDaVenda(int codVenda) {
        CParcela cp = new CParcela();
        tab_parcela = cp.listarPorVenda(codVenda);

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableParcelas, tab_parcela);

        try {
            if (tab_parcela != null && tab_parcela.first()) {
                mostrarDadosParcela();
            } else {
                limparCamposParcela();
            }
        } catch (SQLException ex) {
            System.getLogger(CadBaixaParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void mostrarDadosParcela() {
        try {
            txtCodParcela.setText(tab_parcela.getInt("codparcela") + "");
            txtValorParcela.setText(String.format("%.2f", tab_parcela.getDouble("valorparcela")).replace(",", "."));
            Date dt = tab_parcela.getDate("datavencimento");
            if (dt != null) {
                txtVencimento.setText(dt.toLocalDate().format(FMT_BR));
            }
            String sitNome = tab_parcela.getString("nomesituacao");
            txtSituacaoAtual.setText(sitNome);

            for (int i = 0; i < listaSituacoes.size(); i++) {
                if (listaSituacoes.get(i).getNomesituacao().equalsIgnoreCase(sitNome)) {
                    cbSituacoes.setSelectedIndex(i);
                    break;
                }
            }
        } catch (SQLException ex) {
            System.getLogger(CadBaixaParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void limparDadosVenda() {
        txtCodVenda.setText("");
        txtCliente.setText("");
        txtDataVenda.setText("");
        txtTotalVenda.setText("R$ 0,00");
        txtTotalPago.setText("R$ 0,00");
        txtTotalAberto.setText("R$ 0,00");
        DefaultTableModel model = (DefaultTableModel) jTableParcelas.getModel();
        model.setRowCount(0);
        limparCamposParcela();
        verificarBotoesNavegacao();
    }

    public void limparCamposParcela() {
        txtCodParcela.setText("");
        txtValorParcela.setText("");
        txtVencimento.setText("");
        txtSituacaoAtual.setText("");
    }

    public void verificarBotoesNavegacao() {
        int idx = cbVendas.getSelectedIndex();
        int total = cbVendas.getItemCount();
        if (total <= 0) {
            btnPrimeiraVenda.setEnabled(false);
            btnAnteriorVenda.setEnabled(false);
            btnProximaVenda.setEnabled(false);
            btnUltimaVenda.setEnabled(false);
        } else {
            btnPrimeiraVenda.setEnabled(idx > 0);
            btnAnteriorVenda.setEnabled(idx > 0);
            btnProximaVenda.setEnabled(idx < total - 1);
            btnUltimaVenda.setEnabled(idx < total - 1);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblSelecionarVenda = new javax.swing.JLabel();
        cbVendas = new javax.swing.JComboBox<>();
        btnPrimeiraVenda = new javax.swing.JButton();
        btnAnteriorVenda = new javax.swing.JButton();
        btnProximaVenda = new javax.swing.JButton();
        btnUltimaVenda = new javax.swing.JButton();
        btnReparcelar = new javax.swing.JButton();
        lblCodVenda = new javax.swing.JLabel();
        txtCodVenda = new javax.swing.JTextField();
        lblCliente = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        lblDataVenda = new javax.swing.JLabel();
        txtDataVenda = new javax.swing.JTextField();
        lblTotalVenda = new javax.swing.JLabel();
        txtTotalVenda = new javax.swing.JTextField();
        lblTotalPago = new javax.swing.JLabel();
        txtTotalPago = new javax.swing.JTextField();
        lblTotalAberto = new javax.swing.JLabel();
        txtTotalAberto = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableParcelas = new javax.swing.JTable();
        lblCodParcela = new javax.swing.JLabel();
        txtCodParcela = new javax.swing.JTextField();
        lblValorParcela = new javax.swing.JLabel();
        txtValorParcela = new javax.swing.JTextField();
        lblVencimento = new javax.swing.JLabel();
        txtVencimento = new javax.swing.JTextField();
        lblSituacaoAtual = new javax.swing.JLabel();
        txtSituacaoAtual = new javax.swing.JTextField();
        lblMudarSituacao = new javax.swing.JLabel();
        cbSituacoes = new javax.swing.JComboBox<>();
        btnAlterarSituacao = new javax.swing.JButton();
        btnDarBaixa = new javax.swing.JButton();
        btnEstornar = new javax.swing.JButton();
        btnDarBaixaTodas = new javax.swing.JButton();
        btnFechar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Controle e Baixa de Parcelas");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(51, 51, 255));
        lblTitulo.setText("CONTROLE E BAIXA DE PARCELAS");

        lblSelecionarVenda.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblSelecionarVenda.setText("Selecionar Venda:");

        cbVendas.addActionListener(this::cbVendasActionPerformed);

        btnPrimeiraVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/primeiro.png"))); // NOI18N
        btnPrimeiraVenda.setText("");
        btnPrimeiraVenda.setToolTipText("Primeira Venda");
        btnPrimeiraVenda.addActionListener(this::btnPrimeiraVendaActionPerformed);

        btnAnteriorVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/anterior.png"))); // NOI18N
        btnAnteriorVenda.setText("");
        btnAnteriorVenda.setToolTipText("Venda Anterior");
        btnAnteriorVenda.addActionListener(this::btnAnteriorVendaActionPerformed);

        btnProximaVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/proximo.png"))); // NOI18N
        btnProximaVenda.setText("");
        btnProximaVenda.setToolTipText("Próxima Venda");
        btnProximaVenda.addActionListener(this::btnProximaVendaActionPerformed);

        btnUltimaVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ultimo.png"))); // NOI18N
        btnUltimaVenda.setText("");
        btnUltimaVenda.setToolTipText("Última Venda");
        btnUltimaVenda.addActionListener(this::btnUltimaVendaActionPerformed);

        btnReparcelar.setText("Gerar / Reparcelar...");
        btnReparcelar.setToolTipText("Abrir tela de geração de parcelas");
        btnReparcelar.addActionListener(this::btnReparcelarActionPerformed);

        lblCodVenda.setText("Cód. Venda:");

        txtCodVenda.setEditable(false);

        lblCliente.setText("Cliente:");

        txtCliente.setEditable(false);

        lblDataVenda.setText("Data Venda:");

        txtDataVenda.setEditable(false);

        lblTotalVenda.setText("Total Venda:");

        txtTotalVenda.setEditable(false);
        txtTotalVenda.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        lblTotalPago.setText("Total Pago:");

        txtTotalPago.setEditable(false);
        txtTotalPago.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtTotalPago.setForeground(new java.awt.Color(0, 153, 51));

        lblTotalAberto.setText("Total em Aberto:");

        txtTotalAberto.setEditable(false);
        txtTotalAberto.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        txtTotalAberto.setForeground(new java.awt.Color(204, 0, 0));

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

        lblCodParcela.setText("Cód. Parcela:");

        txtCodParcela.setEditable(false);

        lblValorParcela.setText("Valor Parcela:");

        txtValorParcela.setEditable(false);

        lblVencimento.setText("Vencimento:");

        txtVencimento.setEditable(false);

        lblSituacaoAtual.setText("Situação Atual:");

        txtSituacaoAtual.setEditable(false);
        txtSituacaoAtual.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        lblMudarSituacao.setText("Mudar Situação Para:");

        btnAlterarSituacao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/editar.png"))); // NOI18N
        btnAlterarSituacao.setText("Alterar");
        btnAlterarSituacao.setToolTipText("Atualizar a situação da parcela selecionada");
        btnAlterarSituacao.addActionListener(this::btnAlterarSituacaoActionPerformed);

        btnDarBaixa.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnDarBaixa.setForeground(new java.awt.Color(0, 153, 51));
        btnDarBaixa.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ok.png"))); // NOI18N
        btnDarBaixa.setText("Dar Baixa (Pagar)");
        btnDarBaixa.setToolTipText("Quitar a parcela selecionada");
        btnDarBaixa.addActionListener(this::btnDarBaixaActionPerformed);

        btnEstornar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/voltar.png"))); // NOI18N
        btnEstornar.setText("Estornar (Reabrir)");
        btnEstornar.setToolTipText("Voltar a parcela para ABERTA");
        btnEstornar.addActionListener(this::btnEstornarActionPerformed);

        btnDarBaixaTodas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ok.png"))); // NOI18N
        btnDarBaixaTodas.setText("Quitar Todas as Parcelas");
        btnDarBaixaTodas.setToolTipText("Dar baixa em todas as parcelas desta venda");
        btnDarBaixaTodas.addActionListener(this::btnDarBaixaTodasActionPerformed);

        btnFechar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/fechar.png"))); // NOI18N
        btnFechar.setText("Fechar");
        btnFechar.addActionListener(this::btnFecharActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSelecionarVenda)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbVendas, javax.swing.GroupLayout.PREFERRED_SIZE, 420, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnPrimeiraVenda)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAnteriorVenda)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnProximaVenda)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnUltimaVenda)))
                        .addGap(18, 18, 18)
                        .addComponent(btnReparcelar, javax.swing.GroupLayout.PREFERRED_SIZE, 160, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCodVenda)
                            .addComponent(txtCodVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 75, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCliente)
                            .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblDataVenda)
                            .addComponent(txtDataVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalVenda)
                            .addComponent(txtTotalVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalPago)
                            .addComponent(txtTotalPago, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTotalAberto)
                            .addComponent(txtTotalAberto, javax.swing.GroupLayout.PREFERRED_SIZE, 115, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCodParcela)
                            .addComponent(txtCodParcela, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblValorParcela)
                            .addComponent(txtValorParcela, javax.swing.GroupLayout.PREFERRED_SIZE, 100, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblVencimento)
                            .addComponent(txtVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, 110, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSituacaoAtual)
                            .addComponent(txtSituacaoAtual, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMudarSituacao)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbSituacoes, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAlterarSituacao))))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnDarBaixa, javax.swing.GroupLayout.PREFERRED_SIZE, 190, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEstornar, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDarBaixaTodas, javax.swing.GroupLayout.PREFERRED_SIZE, 210, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnFechar, javax.swing.GroupLayout.PREFERRED_SIZE, 120, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane1))
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(230, 230, 230))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblTitulo)
                .addGap(18, 18, 18)
                .addComponent(lblSelecionarVenda)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbVendas, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnPrimeiraVenda)
                    .addComponent(btnAnteriorVenda)
                    .addComponent(btnProximaVenda)
                    .addComponent(btnUltimaVenda)
                    .addComponent(btnReparcelar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodVenda)
                    .addComponent(lblCliente)
                    .addComponent(lblDataVenda)
                    .addComponent(lblTotalVenda)
                    .addComponent(lblTotalPago)
                    .addComponent(lblTotalAberto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtDataVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalPago, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTotalAberto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodParcela)
                    .addComponent(lblValorParcela)
                    .addComponent(lblVencimento)
                    .addComponent(lblSituacaoAtual)
                    .addComponent(lblMudarSituacao))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodParcela, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtValorParcela, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtVencimento, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtSituacaoAtual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbSituacoes, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAlterarSituacao))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnDarBaixa, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEstornar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnDarBaixaTodas, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnFechar, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(20, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void cbVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbVendasActionPerformed
        if (!carregandoVendas) {
            atualizarVendaSelecionada();
        }
    }//GEN-LAST:event_cbVendasActionPerformed

    private void btnPrimeiraVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiraVendaActionPerformed
        if (cbVendas.getItemCount() > 0) {
            cbVendas.setSelectedIndex(0);
        }
    }//GEN-LAST:event_btnPrimeiraVendaActionPerformed

    private void btnAnteriorVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorVendaActionPerformed
        int idx = cbVendas.getSelectedIndex();
        if (idx > 0) {
            cbVendas.setSelectedIndex(idx - 1);
        }
    }//GEN-LAST:event_btnAnteriorVendaActionPerformed

    private void btnProximaVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximaVendaActionPerformed
        int idx = cbVendas.getSelectedIndex();
        if (idx < cbVendas.getItemCount() - 1) {
            cbVendas.setSelectedIndex(idx + 1);
        }
    }//GEN-LAST:event_btnProximaVendaActionPerformed

    private void btnUltimaVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimaVendaActionPerformed
        int total = cbVendas.getItemCount();
        if (total > 0) {
            cbVendas.setSelectedIndex(total - 1);
        }
    }//GEN-LAST:event_btnUltimaVendaActionPerformed

    private void btnReparcelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnReparcelarActionPerformed
        int idx = cbVendas.getSelectedIndex();
        if (idx < 0 || idx >= listaVendas.size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma venda!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        VendaInfo vi = listaVendas.get(idx);
        CadParcela cad = new CadParcela(null, true, vi.codvenda, vi.nomeCliente, vi.totalVenda);
        cad.setVisible(true);
        atualizarVendaSelecionada();
    }//GEN-LAST:event_btnReparcelarActionPerformed

    private void jTableParcelasMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableParcelasMouseClicked
        int linha = jTableParcelas.getSelectedRow();
        if (linha >= 0 && tab_parcela != null) {
            try {
                if (tab_parcela.absolute(linha + 1)) {
                    mostrarDadosParcela();
                }
            } catch (SQLException ex) {
                System.getLogger(CadBaixaParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jTableParcelasMouseClicked

    private void btnDarBaixaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDarBaixaActionPerformed
        if (txtCodParcela.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma parcela na tabela para dar baixa!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int codParcela = Integer.parseInt(txtCodParcela.getText().trim());
        String valorStr = txtValorParcela.getText();

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Confirmar a BAIXA (pagamento) da parcela #" + codParcela + " no valor de R$ " + valorStr + "?",
                "Confirmar Baixa de Parcela",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            CParcela cp = new CParcela();
            if (cp.darBaixa(codParcela)) {
                atualizarVendaSelecionada();
                JOptionPane.showMessageDialog(this, "Baixa efetuada com sucesso! Parcela #" + codParcela + " marcada como PAGA.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDarBaixaActionPerformed

    private void btnEstornarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEstornarActionPerformed
        if (txtCodParcela.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma parcela na tabela para estornar a baixa!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int codParcela = Integer.parseInt(txtCodParcela.getText().trim());

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Confirmar o ESTORNO da parcela #" + codParcela + "? Ela voltará para a situação ABERTA.",
                "Confirmar Estorno",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            CParcela cp = new CParcela();
            if (cp.estornarBaixa(codParcela)) {
                atualizarVendaSelecionada();
                JOptionPane.showMessageDialog(this, "Estorno realizado com sucesso! Parcela #" + codParcela + " voltou para ABERTA.", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnEstornarActionPerformed

    private void btnAlterarSituacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAlterarSituacaoActionPerformed
        if (txtCodParcela.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione uma parcela na tabela para alterar sua situação!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int idxSit = cbSituacoes.getSelectedIndex();
        if (idxSit < 0 || idxSit >= listaSituacoes.size()) {
            return;
        }
        Situacao sit = listaSituacoes.get(idxSit);
        int codParcela = Integer.parseInt(txtCodParcela.getText().trim());

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja alterar a situação da parcela #" + codParcela + " para '" + sit.getNomesituacao() + "'?",
                "Confirmar Alteração de Situação",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            CParcela cp = new CParcela();
            if (cp.atualizarSituacao(codParcela, sit.getCodsituacao())) {
                atualizarVendaSelecionada();
            }
        }
    }//GEN-LAST:event_btnAlterarSituacaoActionPerformed

    private void btnDarBaixaTodasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDarBaixaTodasActionPerformed
        int idx = cbVendas.getSelectedIndex();
        if (idx < 0 || idx >= listaVendas.size()) {
            JOptionPane.showMessageDialog(this, "Selecione uma venda!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        VendaInfo vi = listaVendas.get(idx);

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente dar BAIXA EM TODAS as parcelas da Venda #" + vi.codvenda + " (" + vi.nomeCliente + ")?",
                "Confirmar Quitação Total",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            CParcela cp = new CParcela();
            if (cp.darBaixaTodas(vi.codvenda)) {
                atualizarVendaSelecionada();
                JOptionPane.showMessageDialog(this, "Todas as parcelas da Venda #" + vi.codvenda + " foram quitadas!", "Sucesso", JOptionPane.INFORMATION_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnDarBaixaTodasActionPerformed

    private void btnFecharActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFecharActionPerformed
        dispose();
    }//GEN-LAST:event_btnFecharActionPerformed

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
                CadBaixaParcela dialog = new CadBaixaParcela(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnAlterarSituacao;
    private javax.swing.JButton btnAnteriorVenda;
    private javax.swing.JButton btnDarBaixa;
    private javax.swing.JButton btnDarBaixaTodas;
    private javax.swing.JButton btnEstornar;
    private javax.swing.JButton btnFechar;
    private javax.swing.JButton btnPrimeiraVenda;
    private javax.swing.JButton btnProximaVenda;
    private javax.swing.JButton btnReparcelar;
    private javax.swing.JButton btnUltimaVenda;
    private javax.swing.JComboBox<String> cbSituacoes;
    private javax.swing.JComboBox<String> cbVendas;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableParcelas;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblCodParcela;
    private javax.swing.JLabel lblCodVenda;
    private javax.swing.JLabel lblDataVenda;
    private javax.swing.JLabel lblMudarSituacao;
    private javax.swing.JLabel lblSelecionarVenda;
    private javax.swing.JLabel lblSituacaoAtual;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalAberto;
    private javax.swing.JLabel lblTotalPago;
    private javax.swing.JLabel lblTotalVenda;
    private javax.swing.JLabel lblValorParcela;
    private javax.swing.JLabel lblVencimento;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtCodParcela;
    private javax.swing.JTextField txtCodVenda;
    private javax.swing.JTextField txtDataVenda;
    private javax.swing.JTextField txtSituacaoAtual;
    private javax.swing.JTextField txtTotalAberto;
    private javax.swing.JTextField txtTotalPago;
    private javax.swing.JTextField txtTotalVenda;
    private javax.swing.JTextField txtValorParcela;
    private javax.swing.JTextField txtVencimento;
    // End of variables declaration//GEN-END:variables
}


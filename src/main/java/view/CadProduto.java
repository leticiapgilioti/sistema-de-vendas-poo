/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import controller.CMarca;
import controller.CProduto;
import controller.CTipo;
import controller.CarregaTabela;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Marca;
import model.Produto;
import model.Tipo;

/**
 *
 * @author Estremote
 */
public class CadProduto extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadProduto.class.getName());

    public ResultSet tab_produto;
    public PreparedStatement ps;

    private final List<Marca> listaMarca = new ArrayList<>();
    private final List<Tipo> listaTipo = new ArrayList<>();

    public CadProduto(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarCombos();
        carregarDados();
    }

    public void carregarCombos() {
        try {
            cbMarca.removeAllItems();
            listaMarca.clear();
            ResultSet rsMarca = new CMarca().listar();
            while (rsMarca != null && rsMarca.next()) {
                Marca m = new Marca(rsMarca.getInt("codmarca"), rsMarca.getString("nomemarca"));
                listaMarca.add(m);
                cbMarca.addItem(m.getNomemarca());
            }

            cbTipo.removeAllItems();
            listaTipo.clear();
            ResultSet rsTipo = new CTipo().listar();
            while (rsTipo != null && rsTipo.next()) {
                Tipo t = new Tipo(rsTipo.getInt("codtipo"), rsTipo.getString("nometipo"));
                listaTipo.add(t);
                cbTipo.addItem(t.getNometipo());
            }
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void carregarDados() {
        CProduto cproduto = new CProduto();
        tab_produto = cproduto.listar();

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableProduto, tab_produto);

        try {
            if (tab_produto != null && tab_produto.first()) {
                mostrarDados();
                ativaCampos();
            } else {
                limparCampos();
            }
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        verificarBotoesNavegacao();
    }

    public void mostrarDados() {
        try {
            txtCodigo.setText(tab_produto.getInt("codproduto") + "");
            txtProduto.setText(tab_produto.getString("nomeproduto"));
            txtQuantidade.setText(tab_produto.getDouble("quantidade") + "");
            txtValor.setText(tab_produto.getDouble("valor") + "");

            int codMarca = tab_produto.getInt("codmarcafk");
            for (int i = 0; i < listaMarca.size(); i++) {
                if (listaMarca.get(i).getCodmarca() == codMarca) {
                    cbMarca.setSelectedIndex(i);
                    break;
                }
            }

            int codTipo = tab_produto.getInt("codtipofk");
            for (int i = 0; i < listaTipo.size(); i++) {
                if (listaTipo.get(i).getCodtipo() == codTipo) {
                    cbTipo.setSelectedIndex(i);
                    break;
                }
            }

            int linha = tab_produto.getRow() - 1;
            if (linha >= 0 && linha < jTableProduto.getRowCount()) {
                jTableProduto.setRowSelectionInterval(linha, linha);
            }
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void verificarBotoesNavegacao() {
        try {
            if (tab_produto == null || (!tab_produto.isFirst() && !tab_produto.isLast() && tab_produto.getRow() == 0)) {
                btnPrimeiro.setEnabled(false);
                btnAnterior.setEnabled(false);
                btnProximo.setEnabled(false);
                btnUltimo.setEnabled(false);
            } else {
                btnPrimeiro.setEnabled(!tab_produto.isFirst());
                btnAnterior.setEnabled(!tab_produto.isFirst());
                btnProximo.setEnabled(!tab_produto.isLast());
                btnUltimo.setEnabled(!tab_produto.isLast());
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
        txtProduto.setText("");
        txtQuantidade.setText("0");
        txtValor.setText("0.00");
        if (cbMarca.getItemCount() > 0) {
            cbMarca.setSelectedIndex(0);
        }
        if (cbTipo.getItemCount() > 0) {
            cbTipo.setSelectedIndex(0);
        }
    }

    public void ativaCampos() {
        txtProduto.setEditable(true);
        txtQuantidade.setEditable(true);
        txtValor.setEditable(true);
    }

    private Produto montarProduto() {
        if (listaMarca.isEmpty() || listaTipo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cadastre ao menos uma Marca e um Tipo antes de salvar o produto!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (txtProduto.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do produto!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        double qtd;
        double valor;
        try {
            qtd = Double.parseDouble(txtQuantidade.getText().trim().replace(",", "."));
            valor = Double.parseDouble(txtValor.getText().trim().replace(",", "."));
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantidade e Valor devem ser numéricos válidos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        Produto p = new Produto();
        p.setNomeproduto(txtProduto.getText().trim());
        p.setQuantidade(qtd);
        p.setValor(valor);
        p.setMarca(listaMarca.get(cbMarca.getSelectedIndex()));
        p.setTipo(listaTipo.get(cbTipo.getSelectedIndex()));
        return p;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblProduto = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNomeProduto = new javax.swing.JLabel();
        txtProduto = new javax.swing.JTextField();
        lblValor = new javax.swing.JLabel();
        txtValor = new javax.swing.JTextField();
        lblMarca = new javax.swing.JLabel();
        cbMarca = new javax.swing.JComboBox<>();
        btnCadMarca = new javax.swing.JButton();
        lblTipo = new javax.swing.JLabel();
        cbTipo = new javax.swing.JComboBox<>();
        btnCadTipo = new javax.swing.JButton();
        lblQuantidade = new javax.swing.JLabel();
        txtQuantidade = new javax.swing.JTextField();
        btnEntradaEstoque = new javax.swing.JButton();
        btnSaidaEstoque = new javax.swing.JButton();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnApagar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableProduto = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Produto");

        lblProduto.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblProduto.setForeground(new java.awt.Color(51, 51, 255));
        lblProduto.setText("CADASTRO DE PRODUTO");

        lblCodigo.setText("Código:");

        txtCodigo.setEditable(false);

        lblNomeProduto.setText("Nome do Produto:");

        txtProduto.setEditable(false);
        txtProduto.setToolTipText("Campo do nome do Produto");

        lblValor.setText("Valor Unitário (R$):");

        txtValor.setEditable(false);

        lblMarca.setText("Marca:");

        btnCadMarca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadMarca.setText("");
        btnCadMarca.setToolTipText("Cadastrar Marca");
        btnCadMarca.addActionListener(this::btnCadMarcaActionPerformed);

        lblTipo.setText("Tipo:");

        btnCadTipo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadTipo.setText("");
        btnCadTipo.setToolTipText("Cadastrar Tipo");
        btnCadTipo.addActionListener(this::btnCadTipoActionPerformed);

        lblQuantidade.setText("Quantidade em Estoque:");

        txtQuantidade.setEditable(false);

        btnEntradaEstoque.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnEntradaEstoque.setText("Entrada Estoque");
        btnEntradaEstoque.setToolTipText("Registrar entrada no estoque do produto selecionado");
        btnEntradaEstoque.addActionListener(this::btnEntradaEstoqueActionPerformed);

        btnSaidaEstoque.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/remover.png"))); // NOI18N
        btnSaidaEstoque.setText("Saída Estoque");
        btnSaidaEstoque.setToolTipText("Registrar saída no estoque do produto selecionado");
        btnSaidaEstoque.addActionListener(this::btnSaidaEstoqueActionPerformed);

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
        btnNovo.setToolTipText("Novo Produto");
        btnNovo.addActionListener(this::btnNovoActionPerformed);

        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/salvar.png"))); // NOI18N
        btnSalvar.setText("Salvar");
        btnSalvar.setToolTipText("Salvar Produto");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/editar.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setToolTipText("Editar Produto");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnApagar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnApagar.setText("Excluir");
        btnApagar.setToolTipText("Apagar Produto");
        btnApagar.addActionListener(this::btnApagarActionPerformed);

        jTableProduto.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Produto", "Estoque", "Valor Unitário", "Marca", "Tipo"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableProduto.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableProdutoMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableProduto);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(24, 24, 24)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCodigo)
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNomeProduto)
                            .addComponent(txtProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 320, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblValor)
                            .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblMarca)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 245, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadMarca)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblTipo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 260, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadTipo))))
                    .addComponent(lblQuantidade)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, 140, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnEntradaEstoque)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSaidaEstoque))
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
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblProduto)
                .addGap(175, 175, 175))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblProduto)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(lblNomeProduto)
                    .addComponent(lblValor))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtValor, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblMarca)
                    .addComponent(lblTipo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadMarca)
                    .addComponent(cbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadTipo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(lblQuantidade)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtQuantidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnEntradaEstoque)
                    .addComponent(btnSaidaEstoque))
                .addGap(20, 20, 20)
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
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(18, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadMarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadMarcaActionPerformed
        CadMarca cadMarca = new CadMarca(null, true);
        cadMarca.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadMarcaActionPerformed

    private void btnCadTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadTipoActionPerformed
        CadTipo cadTipo = new CadTipo(null, true);
        cadTipo.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadTipoActionPerformed

    private void btnEntradaEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEntradaEstoqueActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para dar entrada no estoque!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String input = JOptionPane.showInputDialog(this, "Informe a quantidade de ENTRADA no estoque:", "Entrada de Estoque", JOptionPane.QUESTION_MESSAGE);
        if (input != null && !input.trim().isEmpty()) {
            try {
                double qtd = Double.parseDouble(input.trim().replace(",", "."));
                if (qtd <= 0) {
                    JOptionPane.showMessageDialog(this, "A quantidade deve ser maior que zero!", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int codProd = Integer.parseInt(txtCodigo.getText().trim());
                CProduto cp = new CProduto();
                if (cp.entradaEstoque(codProd, qtd)) {
                    carregarDados();
                    JOptionPane.showMessageDialog(this, "Entrada de estoque realizada com sucesso!", "Estoque", JOptionPane.INFORMATION_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantidade inválida!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnEntradaEstoqueActionPerformed

    private void btnSaidaEstoqueActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSaidaEstoqueActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um produto para dar saída no estoque!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String input = JOptionPane.showInputDialog(this, "Informe a quantidade de SAÍDA do estoque:", "Saída de Estoque", JOptionPane.QUESTION_MESSAGE);
        if (input != null && !input.trim().isEmpty()) {
            try {
                double qtd = Double.parseDouble(input.trim().replace(",", "."));
                if (qtd <= 0) {
                    JOptionPane.showMessageDialog(this, "A quantidade deve ser maior que zero!", "Aviso", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                int codProd = Integer.parseInt(txtCodigo.getText().trim());
                CProduto cp = new CProduto();
                if (cp.saidaEstoque(codProd, qtd)) {
                    carregarDados();
                    JOptionPane.showMessageDialog(this, "Saída de estoque realizada com sucesso!", "Estoque", JOptionPane.INFORMATION_MESSAGE);
                } else {
                    JOptionPane.showMessageDialog(this, "Estoque insuficiente para realizar a saída!", "Estoque Insuficiente", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Quantidade inválida!", "Erro", JOptionPane.ERROR_MESSAGE);
            }
        }
    }//GEN-LAST:event_btnSaidaEstoqueActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        limparCampos();
        ativaCampos();
        txtProduto.requestFocus();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        // se já tem código na tela, o registro já existe: atualiza em vez de criar outro
        if (!txtCodigo.getText().trim().isEmpty()) {
            btnEditarActionPerformed(evt);
            return;
        }
        Produto produto = montarProduto();
        if (produto == null) {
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
            CProduto cp = new CProduto();
            cp.inserir(produto);
            carregarDados();
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um registro para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Produto produto = montarProduto();
        if (produto == null) {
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
            produto.setCodproduto(Integer.parseInt(txtCodigo.getText().trim()));
            CProduto cp = new CProduto();
            cp.editar(produto);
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
            CProduto cp = new CProduto();
            if (!cp.remover(valor)) {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir este produto.\nEle está em alguma venda. Remova-o das vendas primeiro.", "Não foi possível excluir", JOptionPane.ERROR_MESSAGE);
            }
            carregarDados();
        }
    }//GEN-LAST:event_btnApagarActionPerformed

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        try {
            if (tab_produto != null && tab_produto.first()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        try {
            if (tab_produto != null && !tab_produto.isFirst() && tab_produto.previous()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        try {
            if (tab_produto != null && !tab_produto.isLast() && tab_produto.next()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        try {
            if (tab_produto != null && tab_produto.last()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void jTableProdutoMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableProdutoMouseClicked
        int linha = jTableProduto.getSelectedRow();
        if (linha >= 0 && tab_produto != null) {
            try {
                if (tab_produto.absolute(linha + 1)) {
                    mostrarDados();
                    ativaCampos();
                    verificarBotoesNavegacao();
                }
            } catch (SQLException ex) {
                System.getLogger(CadProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jTableProdutoMouseClicked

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
                CadProduto dialog = new CadProduto(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnCadMarca;
    private javax.swing.JButton btnCadTipo;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEntradaEstoque;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnSaidaEstoque;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JComboBox<String> cbMarca;
    private javax.swing.JComboBox<String> cbTipo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableProduto;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblMarca;
    private javax.swing.JLabel lblNomeProduto;
    private javax.swing.JLabel lblProduto;
    private javax.swing.JLabel lblQuantidade;
    private javax.swing.JLabel lblTipo;
    private javax.swing.JLabel lblValor;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtProduto;
    private javax.swing.JTextField txtQuantidade;
    private javax.swing.JTextField txtValor;
    // End of variables declaration//GEN-END:variables
}


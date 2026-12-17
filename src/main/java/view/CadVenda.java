/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import controller.CCliente;
import controller.CMarca;
import controller.CProduto;
import controller.CTipo;
import controller.CVenda;
import controller.CarregaTabela;
import java.sql.Date;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;
import model.Cliente;
import model.Marca;
import model.Produto;
import model.Tipo;
import model.Venda;

/**
 *
 * @author Estremote
 */
public class CadVenda extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadVenda.class.getName());

    public ResultSet tab_venda;
    public ResultSet tab_itens;

    private final List<Cliente> listaCliente = new ArrayList<>();
    private final List<Marca> listaMarca = new ArrayList<>();
    private final List<Tipo> listaTipo = new ArrayList<>();
    private final List<Produto> listaTodosProdutos = new ArrayList<>();
    private final List<Produto> listaProdutosFiltrados = new ArrayList<>();

    private boolean carregandoFiltros = false;

    public CadVenda(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarCombos();
        carregarVendas();
    }

    public void carregarCombos() {
        carregandoFiltros = true;
        try {
            // Clientes
            cbCliente.removeAllItems();
            listaCliente.clear();
            ResultSet rsCli = new CCliente().listar();
            while (rsCli != null && rsCli.next()) {
                Cliente c = new Cliente();
                c.setCodcliente(rsCli.getInt("codcliente"));
                c.setNomecliente(rsCli.getString("nomecliente"));
                listaCliente.add(c);
                cbCliente.addItem(c.getNomecliente());
            }

            // Marcas (com opção "Todas" para filtro de critério)
            cbFiltroMarca.removeAllItems();
            listaMarca.clear();
            cbFiltroMarca.addItem("Todas");
            ResultSet rsMarca = new CMarca().listar();
            while (rsMarca != null && rsMarca.next()) {
                Marca m = new Marca(rsMarca.getInt("codmarca"), rsMarca.getString("nomemarca"));
                listaMarca.add(m);
                cbFiltroMarca.addItem(m.getNomemarca());
            }

            // Tipos (com opção "Todos" para filtro de critério)
            cbFiltroTipo.removeAllItems();
            listaTipo.clear();
            cbFiltroTipo.addItem("Todos");
            ResultSet rsTipo = new CTipo().listar();
            while (rsTipo != null && rsTipo.next()) {
                Tipo t = new Tipo(rsTipo.getInt("codtipo"), rsTipo.getString("nometipo"));
                listaTipo.add(t);
                cbFiltroTipo.addItem(t.getNometipo());
            }

            carregarListaProdutos();
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } finally {
            carregandoFiltros = false;
        }
        filtrarProdutosPorCriterio();
    }

    public void carregarListaProdutos() {
        listaTodosProdutos.clear();
        try {
            ResultSet rsProd = new CProduto().listar();
            while (rsProd != null && rsProd.next()) {
                Marca m = new Marca(rsProd.getInt("codmarcafk"), rsProd.getString("nomemarca"));
                Tipo t = new Tipo(rsProd.getInt("codtipofk"), rsProd.getString("nometipo"));
                Produto p = new Produto(
                        rsProd.getInt("codproduto"),
                        rsProd.getString("nomeproduto"),
                        rsProd.getDouble("quantidade"),
                        rsProd.getDouble("valor"),
                        m,
                        t
                );
                listaTodosProdutos.add(p);
            }
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void filtrarProdutosPorCriterio() {
        if (carregandoFiltros) {
            return;
        }
        int idxMarca = cbFiltroMarca.getSelectedIndex();
        int idxTipo = cbFiltroTipo.getSelectedIndex();

        Integer codMarcaFiltro = (idxMarca > 0 && idxMarca - 1 < listaMarca.size())
                ? listaMarca.get(idxMarca - 1).getCodmarca() : null;
        Integer codTipoFiltro = (idxTipo > 0 && idxTipo - 1 < listaTipo.size())
                ? listaTipo.get(idxTipo - 1).getCodtipo() : null;

        cbProduto.removeAllItems();
        listaProdutosFiltrados.clear();

        for (Produto p : listaTodosProdutos) {
            boolean atendeMarca = (codMarcaFiltro == null)
                    || (p.getMarca() != null && p.getMarca().getCodmarca() == codMarcaFiltro);
            boolean atendeTipo = (codTipoFiltro == null)
                    || (p.getTipo() != null && p.getTipo().getCodtipo() == codTipoFiltro);

            if (atendeMarca && atendeTipo) {
                listaProdutosFiltrados.add(p);
                cbProduto.addItem(p.getNomeproduto());
            }
        }
        atualizarCamposProdutoSelecionado();
    }

    public void atualizarCamposProdutoSelecionado() {
        int idx = cbProduto.getSelectedIndex();
        if (idx >= 0 && idx < listaProdutosFiltrados.size()) {
            Produto p = listaProdutosFiltrados.get(idx);
            double estoqueAtual = new CProduto().consultarEstoque(p.getCodproduto());
            p.setQuantidade(estoqueAtual);
            txtValorUnitario.setText(String.format("%.2f", p.getValor()).replace(",", "."));
            txtEstoqueDisponivel.setText(String.format("%.2f", estoqueAtual).replace(",", "."));
        } else {
            txtValorUnitario.setText("0.00");
            txtEstoqueDisponivel.setText("0.00");
        }
    }

    public void carregarVendas() {
        CVenda cvenda = new CVenda();
        tab_venda = cvenda.listarVendas();

        try {
            if (tab_venda != null && tab_venda.last()) {
                mostrarDadosVenda();
            } else {
                iniciarNovaVendaEmBranco();
            }
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        verificarBotoesNavegacao();
    }

    public void iniciarNovaVendaEmBranco() {
        txtCodigoVenda.setText("");
        if (cbCliente.getItemCount() > 0) {
            cbCliente.setSelectedIndex(0);
        }
        DefaultTableModel modelo = (DefaultTableModel) jTableItensVenda.getModel();
        modelo.setNumRows(0);
        atualizarLabelTotalGeral(0.0);
        verificarBotoesNavegacao();
    }

    public void mostrarDadosVenda() {
        try {
            int codVenda = tab_venda.getInt("codvenda");
            txtCodigoVenda.setText(codVenda + "");

            int codCliente = tab_venda.getInt("codclientefk");
            for (int i = 0; i < listaCliente.size(); i++) {
                if (listaCliente.get(i).getCodcliente() == codCliente) {
                    cbCliente.setSelectedIndex(i);
                    break;
                }
            }

            carregarItensDaVendaAtual(codVenda);
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void carregarItensDaVendaAtual(int codVenda) {
        CVenda cvenda = new CVenda();
        tab_itens = cvenda.listarItensVenda(codVenda);

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableItensVenda, tab_itens);

        double total = cvenda.calcularTotalVenda(codVenda);
        atualizarLabelTotalGeral(total);
        atualizarCamposProdutoSelecionado();
    }

    public void atualizarLabelTotalGeral(double total) {
        lblTotalGeral.setText(String.format("TOTAL GERAL: R$ %.2f", total));
    }

    public void verificarBotoesNavegacao() {
        try {
            if (tab_venda == null || (!tab_venda.isFirst() && !tab_venda.isLast() && tab_venda.getRow() == 0)) {
                btnPrimeiro.setEnabled(false);
                btnAnterior.setEnabled(false);
                btnProximo.setEnabled(false);
                btnUltimo.setEnabled(false);
            } else {
                btnPrimeiro.setEnabled(!tab_venda.isFirst());
                btnAnterior.setEnabled(!tab_venda.isFirst());
                btnProximo.setEnabled(!tab_venda.isLast());
                btnUltimo.setEnabled(!tab_venda.isLast());
            }
        } catch (SQLException ex) {
            btnPrimeiro.setEnabled(false);
            btnAnterior.setEnabled(false);
            btnProximo.setEnabled(false);
            btnUltimo.setEnabled(false);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        lblCodVenda = new javax.swing.JLabel();
        txtCodigoVenda = new javax.swing.JTextField();
        lblCliente = new javax.swing.JLabel();
        cbCliente = new javax.swing.JComboBox<>();
        btnCadCliente = new javax.swing.JButton();
        lblNavegacaoVenda = new javax.swing.JLabel();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnNovaVenda = new javax.swing.JButton();
        btnExcluirVenda = new javax.swing.JButton();
        lblFiltroMarca = new javax.swing.JLabel();
        cbFiltroMarca = new javax.swing.JComboBox<>();
        btnCadMarca = new javax.swing.JButton();
        lblFiltroTipo = new javax.swing.JLabel();
        cbFiltroTipo = new javax.swing.JComboBox<>();
        btnCadTipo = new javax.swing.JButton();
        lblProduto = new javax.swing.JLabel();
        cbProduto = new javax.swing.JComboBox<>();
        btnCadProduto = new javax.swing.JButton();
        lblValorUnitario = new javax.swing.JLabel();
        txtValorUnitario = new javax.swing.JTextField();
        lblEstoqueDisponivel = new javax.swing.JLabel();
        txtEstoqueDisponivel = new javax.swing.JTextField();
        lblQuantidadeVenda = new javax.swing.JLabel();
        txtQuantidadeVenda = new javax.swing.JTextField();
        btnAdicionarItem = new javax.swing.JButton();
        btnRemoverItem = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableItensVenda = new javax.swing.JTable();
        btnFinalizarParcelar = new javax.swing.JButton();
        lblTotalGeral = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Venda de Produtos");

        lblTitulo.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblTitulo.setForeground(new java.awt.Color(51, 51, 255));
        lblTitulo.setText("VENDA DE PRODUTOS");

        lblCodVenda.setText("Cód. Venda:");

        txtCodigoVenda.setEditable(false);

        lblCliente.setText("Cliente:");

        btnCadCliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadCliente.setText("");
        btnCadCliente.setToolTipText("Cadastrar Cliente");
        btnCadCliente.addActionListener(this::btnCadClienteActionPerformed);

        lblNavegacaoVenda.setText("Vendas Realizadas:");

        btnPrimeiro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/primeiro.png"))); // NOI18N
        btnPrimeiro.setText("");
        btnPrimeiro.setToolTipText("Primeira Venda");
        btnPrimeiro.addActionListener(this::btnPrimeiroActionPerformed);

        btnAnterior.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/anterior.png"))); // NOI18N
        btnAnterior.setText("");
        btnAnterior.setToolTipText("Venda Anterior");
        btnAnterior.addActionListener(this::btnAnteriorActionPerformed);

        btnProximo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/proximo.png"))); // NOI18N
        btnProximo.setText("");
        btnProximo.setToolTipText("Próxima Venda");
        btnProximo.addActionListener(this::btnProximoActionPerformed);

        btnUltimo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ultimo.png"))); // NOI18N
        btnUltimo.setText("");
        btnUltimo.setToolTipText("Última Venda");
        btnUltimo.addActionListener(this::btnUltimoActionPerformed);

        btnNovaVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/novo.png"))); // NOI18N
        btnNovaVenda.setText("Nova Venda");
        btnNovaVenda.setToolTipText("Iniciar Nova Venda");
        btnNovaVenda.addActionListener(this::btnNovaVendaActionPerformed);

        btnExcluirVenda.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnExcluirVenda.setText("Excluir Venda");
        btnExcluirVenda.setToolTipText("Excluir Venda e Devolver Itens ao Estoque");
        btnExcluirVenda.addActionListener(this::btnExcluirVendaActionPerformed);

        lblFiltroMarca.setText("Critério Marca:");

        cbFiltroMarca.addActionListener(this::cbFiltroMarcaActionPerformed);

        btnCadMarca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadMarca.setText("");
        btnCadMarca.setToolTipText("Cadastrar Marca");
        btnCadMarca.addActionListener(this::btnCadMarcaActionPerformed);

        lblFiltroTipo.setText("Critério Tipo:");

        cbFiltroTipo.addActionListener(this::cbFiltroTipoActionPerformed);

        btnCadTipo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadTipo.setText("");
        btnCadTipo.setToolTipText("Cadastrar Tipo");
        btnCadTipo.addActionListener(this::btnCadTipoActionPerformed);

        lblProduto.setText("Produto:");

        cbProduto.addActionListener(this::cbProdutoActionPerformed);

        btnCadProduto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadProduto.setText("");
        btnCadProduto.setToolTipText("Cadastrar Produto");
        btnCadProduto.addActionListener(this::btnCadProdutoActionPerformed);

        lblValorUnitario.setText("Valor Unitário (R$):");

        txtValorUnitario.setEditable(false);

        lblEstoqueDisponivel.setText("Estoque Disponível:");

        txtEstoqueDisponivel.setEditable(false);

        lblQuantidadeVenda.setText("Quantidade Vendida:");

        txtQuantidadeVenda.setText("1");

        btnAdicionarItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnAdicionarItem.setText("Inserir / Alterar Item");
        btnAdicionarItem.setToolTipText("Inserir produto na venda ou alterar quantidade se já existir");
        btnAdicionarItem.addActionListener(this::btnAdicionarItemActionPerformed);

        btnRemoverItem.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/remover.png"))); // NOI18N
        btnRemoverItem.setText("Excluir Item");
        btnRemoverItem.setToolTipText("Remover item selecionado e devolver ao estoque");
        btnRemoverItem.addActionListener(this::btnRemoverItemActionPerformed);

        jTableItensVenda.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Cód. Produto", "Produto", "Valor Unitário", "Quantidade Vendida", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableItensVenda.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableItensVendaMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableItensVenda);

        btnFinalizarParcelar.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnFinalizarParcelar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/ok.png"))); // NOI18N
        btnFinalizarParcelar.setText("Finalizar / Parcelar Venda");
        btnFinalizarParcelar.setToolTipText("Finalizar a venda e gerar as parcelas");
        btnFinalizarParcelar.addActionListener(this::btnFinalizarParcelarActionPerformed);

        lblTotalGeral.setFont(new java.awt.Font("Segoe UI", 1, 36)); // NOI18N
        lblTotalGeral.setForeground(new java.awt.Color(0, 0, 255));
        lblTotalGeral.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lblTotalGeral.setText("TOTAL GERAL: R$ 0,00");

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
                            .addComponent(txtCodigoVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCliente)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 330, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadCliente)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNavegacaoVenda)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(btnPrimeiro)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnAnterior)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnProximo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnUltimo)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnNovaVenda)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnExcluirVenda))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFiltroMarca)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbFiltroMarca, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadMarca)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblFiltroTipo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbFiltroTipo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadTipo)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblProduto)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbProduto, javax.swing.GroupLayout.PREFERRED_SIZE, 240, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadProduto))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblValorUnitario)
                            .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblEstoqueDisponivel)
                            .addComponent(txtEstoqueDisponivel, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblQuantidadeVenda)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(txtQuantidadeVenda, javax.swing.GroupLayout.PREFERRED_SIZE, 130, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(btnAdicionarItem)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(btnRemoverItem))))
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnFinalizarParcelar, javax.swing.GroupLayout.PREFERRED_SIZE, 230, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(lblTotalGeral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                .addContainerGap(24, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo)
                .addGap(265, 265, 265))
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
                    .addComponent(lblNavegacaoVenda))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigoVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadCliente)
                    .addComponent(btnPrimeiro)
                    .addComponent(btnAnterior)
                    .addComponent(btnProximo)
                    .addComponent(btnUltimo)
                    .addComponent(btnNovaVenda)
                    .addComponent(btnExcluirVenda))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblFiltroMarca)
                    .addComponent(lblFiltroTipo)
                    .addComponent(lblProduto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbFiltroMarca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadMarca)
                    .addComponent(cbFiltroTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadTipo)
                    .addComponent(cbProduto, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadProduto))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblValorUnitario)
                    .addComponent(lblEstoqueDisponivel)
                    .addComponent(lblQuantidadeVenda))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtValorUnitario, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtEstoqueDisponivel, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtQuantidadeVenda, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAdicionarItem)
                    .addComponent(btnRemoverItem))
                .addGap(18, 18, 18)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 200, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(lblTotalGeral, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnFinalizarParcelar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addContainerGap(16, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCadClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadClienteActionPerformed
        CadCliente cadCliente = new CadCliente(null, true);
        cadCliente.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadClienteActionPerformed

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

    private void btnCadProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadProdutoActionPerformed
        CadProduto cadProduto = new CadProduto(null, true);
        cadProduto.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadProdutoActionPerformed

    private void cbFiltroMarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFiltroMarcaActionPerformed
        filtrarProdutosPorCriterio();
    }//GEN-LAST:event_cbFiltroMarcaActionPerformed

    private void cbFiltroTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbFiltroTipoActionPerformed
        filtrarProdutosPorCriterio();
    }//GEN-LAST:event_cbFiltroTipoActionPerformed

    private void cbProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbProdutoActionPerformed
        atualizarCamposProdutoSelecionado();
    }//GEN-LAST:event_cbProdutoActionPerformed

    private void btnNovaVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovaVendaActionPerformed
        if (listaCliente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cadastre ao menos um Cliente antes de iniciar uma venda!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja iniciar uma Nova Venda para o cliente selecionado?",
                "Confirmar Nova Venda",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.QUESTION_MESSAGE
        );
        if (resposta == JOptionPane.YES_OPTION) {
            Venda venda = new Venda();
            venda.setCliente(listaCliente.get(cbCliente.getSelectedIndex()));
            venda.setDatavenda(new Date(System.currentTimeMillis()));

            CVenda cv = new CVenda();
            int novoCod = cv.criarVenda(venda);
            if (novoCod > 0) {
                carregarVendas();
            }
        }
    }//GEN-LAST:event_btnNovaVendaActionPerformed

    private void btnExcluirVendaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnExcluirVendaActionPerformed
        if (txtCodigoVenda.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhuma venda selecionada para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Excluir esta venda? Todos os itens retornarão ao estoque.",
                "Confirmar Exclusão da Venda",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );
        if (resposta == JOptionPane.YES_OPTION) {
            int codVenda = Integer.parseInt(txtCodigoVenda.getText().trim());
            CVenda cv = new CVenda();
            cv.removerVenda(codVenda);
            carregarListaProdutos();
            filtrarProdutosPorCriterio();
            carregarVendas();
        }
    }//GEN-LAST:event_btnExcluirVendaActionPerformed

    private void btnAdicionarItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAdicionarItemActionPerformed
        if (listaCliente.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Cadastre e selecione um Cliente antes de vender produtos!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int idxProd = cbProduto.getSelectedIndex();
        if (idxProd < 0 || idxProd >= listaProdutosFiltrados.size()) {
            JOptionPane.showMessageDialog(this, "Selecione um Produto!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double qtdInformada;
        try {
            qtdInformada = Double.parseDouble(txtQuantidadeVenda.getText().trim().replace(",", "."));
            if (qtdInformada <= 0) {
                JOptionPane.showMessageDialog(this, "A quantidade vendida deve ser maior que zero!", "Aviso", JOptionPane.WARNING_MESSAGE);
                return;
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Informe uma quantidade numérica válida!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        CVenda cvenda = new CVenda();
        int codVenda;
        if (txtCodigoVenda.getText().trim().isEmpty()) {
            Venda novaVenda = new Venda();
            novaVenda.setCliente(listaCliente.get(cbCliente.getSelectedIndex()));
            novaVenda.setDatavenda(new Date(System.currentTimeMillis()));
            codVenda = cvenda.criarVenda(novaVenda);
            if (codVenda <= 0) {
                JOptionPane.showMessageDialog(this, "Erro ao criar a venda!", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }
            txtCodigoVenda.setText(codVenda + "");
        } else {
            codVenda = Integer.parseInt(txtCodigoVenda.getText().trim());
        }

        Produto prod = listaProdutosFiltrados.get(idxProd);
        double qtdExistente = cvenda.buscarQuantidadeProdutoNaVenda(codVenda, prod.getCodproduto());
        double novaQuantidadeFinal = qtdInformada;

        if (qtdExistente > 0) {
            // Produto já está inserido na venda -> alterar somente a quantidade vendida
            String[] opcoes = {"Alterar para " + qtdInformada, "Somar (+" + qtdInformada + " = " + (qtdExistente + qtdInformada) + ")", "Cancelar"};
            int escolha = JOptionPane.showOptionDialog(
                    this,
                    "O produto '" + prod.getNomeproduto() + "' já está inserido nesta venda (Qtd atual: " + qtdExistente + ").\n"
                    + "Como deseja alterar a quantidade vendida?",
                    "Produto Já Inserido na Venda",
                    JOptionPane.DEFAULT_OPTION,
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opcoes,
                    opcoes[0]
            );
            if (escolha == 0) {
                novaQuantidadeFinal = qtdInformada;
            } else if (escolha == 1) {
                novaQuantidadeFinal = qtdExistente + qtdInformada;
            } else {
                return;
            }
        } else {
            int confirma = JOptionPane.showConfirmDialog(
                    this,
                    "Deseja realmente Salvar este item na venda?",
                    "Confirmar Inclusão de Item",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.QUESTION_MESSAGE
            );
            if (confirma != JOptionPane.YES_OPTION) {
                return;
            }
        }

        boolean sucesso = cvenda.salvarOuAlterarItem(codVenda, prod.getCodproduto(), novaQuantidadeFinal, prod.getValor());
        if (!sucesso) {
            JOptionPane.showMessageDialog(this, "Estoque insuficiente para a quantidade solicitada!", "Estoque Insuficiente", JOptionPane.WARNING_MESSAGE);
            return;
        }

        carregarItensDaVendaAtual(codVenda);
    }//GEN-LAST:event_btnAdicionarItemActionPerformed

    private void btnRemoverItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRemoverItemActionPerformed
        if (txtCodigoVenda.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nenhuma venda ativa!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int linha = jTableItensVenda.getSelectedRow();
        if (linha < 0) {
            JOptionPane.showMessageDialog(this, "Selecione um item na tabela para excluir!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }

        int codProduto = Integer.parseInt(jTableItensVenda.getValueAt(linha, 0).toString());
        String nomeProduto = jTableItensVenda.getValueAt(linha, 1).toString();

        int resposta = JOptionPane.showConfirmDialog(
                this,
                "Deseja realmente Excluir o item '" + nomeProduto + "' da venda?\nA quantidade vendida retornará ao estoque do produto.",
                "Confirmar Exclusão de Item",
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
        );

        if (resposta == JOptionPane.YES_OPTION) {
            int codVenda = Integer.parseInt(txtCodigoVenda.getText().trim());
            CVenda cvenda = new CVenda();
            if (cvenda.removerItem(codVenda, codProduto)) {
                carregarItensDaVendaAtual(codVenda);
            }
        }
    }//GEN-LAST:event_btnRemoverItemActionPerformed

    private void btnFinalizarParcelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnFinalizarParcelarActionPerformed
        if (txtCodigoVenda.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Inicie uma venda e adicione ao menos um item antes de finalizar e parcelar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int codVenda = Integer.parseInt(txtCodigoVenda.getText().trim());
        double totalVenda = new CVenda().calcularTotalVenda(codVenda);
        if (totalVenda <= 0) {
            JOptionPane.showMessageDialog(this, "Adicione ao menos um produto na venda antes de finalizar e parcelar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String nomeCliente = cbCliente.getSelectedItem() != null ? cbCliente.getSelectedItem().toString() : "";
        CadParcela cadParcela = new CadParcela(null, true, codVenda, nomeCliente, totalVenda);
        cadParcela.setVisible(true);
    }//GEN-LAST:event_btnFinalizarParcelarActionPerformed

    private void jTableItensVendaMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableItensVendaMouseClicked
        int linha = jTableItensVenda.getSelectedRow();
        if (linha >= 0) {
            int codProd = Integer.parseInt(jTableItensVenda.getValueAt(linha, 0).toString());
            String qtdStr = jTableItensVenda.getValueAt(linha, 3).toString();
            txtQuantidadeVenda.setText(qtdStr);

            for (int i = 0; i < listaProdutosFiltrados.size(); i++) {
                if (listaProdutosFiltrados.get(i).getCodproduto() == codProd) {
                    cbProduto.setSelectedIndex(i);
                    break;
                }
            }
        }
    }//GEN-LAST:event_jTableItensVendaMouseClicked

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        try {
            if (tab_venda != null && tab_venda.first()) {
                mostrarDadosVenda();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        try {
            if (tab_venda != null && !tab_venda.isFirst() && tab_venda.previous()) {
                mostrarDadosVenda();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        try {
            if (tab_venda != null && !tab_venda.isLast() && tab_venda.next()) {
                mostrarDadosVenda();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        try {
            if (tab_venda != null && tab_venda.last()) {
                mostrarDadosVenda();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnUltimoActionPerformed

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
                CadVenda dialog = new CadVenda(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnAdicionarItem;
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnCadCliente;
    private javax.swing.JButton btnCadMarca;
    private javax.swing.JButton btnCadProduto;
    private javax.swing.JButton btnCadTipo;
    private javax.swing.JButton btnExcluirVenda;
    private javax.swing.JButton btnFinalizarParcelar;
    private javax.swing.JButton btnNovaVenda;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnRemoverItem;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JComboBox<String> cbCliente;
    private javax.swing.JComboBox<String> cbFiltroMarca;
    private javax.swing.JComboBox<String> cbFiltroTipo;
    private javax.swing.JComboBox<String> cbProduto;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableItensVenda;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblCodVenda;
    private javax.swing.JLabel lblEstoqueDisponivel;
    private javax.swing.JLabel lblFiltroMarca;
    private javax.swing.JLabel lblFiltroTipo;
    private javax.swing.JLabel lblNavegacaoVenda;
    private javax.swing.JLabel lblProduto;
    private javax.swing.JLabel lblQuantidadeVenda;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JLabel lblTotalGeral;
    private javax.swing.JLabel lblValorUnitario;
    private javax.swing.JTextField txtCodigoVenda;
    private javax.swing.JTextField txtEstoqueDisponivel;
    private javax.swing.JTextField txtQuantidadeVenda;
    private javax.swing.JTextField txtValorUnitario;
    // End of variables declaration//GEN-END:variables
}

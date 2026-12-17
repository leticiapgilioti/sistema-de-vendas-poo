/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JDialog.java to edit this template
 */
package view;

import controller.CBairro;
import controller.CCep;
import controller.CCidade;
import controller.CCliente;
import controller.CRua;
import controller.CSexo;
import controller.CUf;
import controller.CarregaTabela;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import model.Bairro;
import model.Cep;
import model.Cidade;
import model.Cliente;
import model.Rua;
import model.Sexo;
import model.Uf;

/**
 *
 * @author Estremote
 */
public class CadCliente extends javax.swing.JDialog {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(CadCliente.class.getName());

    public ResultSet tab_cliente;
    public PreparedStatement ps;

    private final List<Sexo> listaSexo = new ArrayList<>();
    private final List<Cidade> listaCidade = new ArrayList<>();
    private final List<Rua> listaRua = new ArrayList<>();
    private final List<Bairro> listaBairro = new ArrayList<>();
    private final List<Cep> listaCep = new ArrayList<>();
    private final List<Uf> listaUf = new ArrayList<>();

    /**
     * Creates new form CadCliente
     */
    public CadCliente(java.awt.Frame parent, boolean modal) {
        super(parent, modal);
        initComponents();
        setLocationRelativeTo(null);
        carregarCombos();
        carregarDados();
    }

    public void carregarCombos() {
        try {
            // Sexo
            cbSexo.removeAllItems();
            listaSexo.clear();
            ResultSet rsSexo = new CSexo().listar();
            while (rsSexo != null && rsSexo.next()) {
                Sexo s = new Sexo(rsSexo.getInt("codsexo"), rsSexo.getString("nomesexo"));
                listaSexo.add(s);
                cbSexo.addItem(s.getNomesexo());
            }

            // Cidade
            cbCidade.removeAllItems();
            listaCidade.clear();
            ResultSet rsCidade = new CCidade().listar();
            while (rsCidade != null && rsCidade.next()) {
                Cidade c = new Cidade(rsCidade.getInt("codcidade"), rsCidade.getString("nomecidade"));
                listaCidade.add(c);
                cbCidade.addItem(c.getNomecidade());
            }

            // Rua
            cbRua.removeAllItems();
            listaRua.clear();
            ResultSet rsRua = new CRua().listar();
            while (rsRua != null && rsRua.next()) {
                Rua r = new Rua(rsRua.getInt("codrua"), rsRua.getString("nomerua"));
                listaRua.add(r);
                cbRua.addItem(r.getNomerua());
            }

            // Bairro
            cbBairro.removeAllItems();
            listaBairro.clear();
            ResultSet rsBairro = new CBairro().listar();
            while (rsBairro != null && rsBairro.next()) {
                Bairro b = new Bairro(rsBairro.getInt("codbairro"), rsBairro.getString("nomebairro"));
                listaBairro.add(b);
                cbBairro.addItem(b.getNomebairro());
            }

            // CEP
            cbCep.removeAllItems();
            listaCep.clear();
            ResultSet rsCep = new CCep().listar();
            while (rsCep != null && rsCep.next()) {
                Cep cep = new Cep(rsCep.getInt("codcep"), rsCep.getString("numerocep"));
                listaCep.add(cep);
                cbCep.addItem(cep.getNumerocep());
            }

            // UF
            cbUf.removeAllItems();
            listaUf.clear();
            ResultSet rsUf = new CUf().listar();
            while (rsUf != null && rsUf.next()) {
                Uf u = new Uf(rsUf.getInt("coduf"), rsUf.getString("nomeuf"), rsUf.getString("sigla"));
                listaUf.add(u);
                cbUf.addItem(u.getNomeuf() + " (" + u.getSigla() + ")");
            }
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void carregarDados() {
        CCliente ccliente = new CCliente();
        tab_cliente = ccliente.listar();

        CarregaTabela ct = new CarregaTabela();
        ct.carregarTabela(jTableCliente, tab_cliente);

        try {
            if (tab_cliente != null && tab_cliente.first()) {
                mostrarDados();
                ativaCampos();
            } else {
                limparCampos();
            }
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        verificarBotoesNavegacao();
    }

    public void mostrarDados() {
        try {
            txtCodigo.setText(tab_cliente.getInt("codcliente") + "");
            txtCliente.setText(tab_cliente.getString("nomecliente"));
            txtRg.setText(tab_cliente.getString("rg"));
            txtCpf.setText(tab_cliente.getString("cpf"));
            txtNumeroCasa.setText(tab_cliente.getString("numerocasa"));

            int codSexo = tab_cliente.getInt("codsexofk");
            for (int i = 0; i < listaSexo.size(); i++) {
                if (listaSexo.get(i).getCodsexo() == codSexo) {
                    cbSexo.setSelectedIndex(i);
                    break;
                }
            }

            int codCidade = tab_cliente.getInt("codcidadefk");
            for (int i = 0; i < listaCidade.size(); i++) {
                if (listaCidade.get(i).getCodcidade() == codCidade) {
                    cbCidade.setSelectedIndex(i);
                    break;
                }
            }

            int codRua = tab_cliente.getInt("codruafk");
            for (int i = 0; i < listaRua.size(); i++) {
                if (listaRua.get(i).getCodrua() == codRua) {
                    cbRua.setSelectedIndex(i);
                    break;
                }
            }

            int codBairro = tab_cliente.getInt("codbairrofk");
            for (int i = 0; i < listaBairro.size(); i++) {
                if (listaBairro.get(i).getCodbairro() == codBairro) {
                    cbBairro.setSelectedIndex(i);
                    break;
                }
            }

            int codCep = tab_cliente.getInt("codcepfk");
            for (int i = 0; i < listaCep.size(); i++) {
                if (listaCep.get(i).getCodcep() == codCep) {
                    cbCep.setSelectedIndex(i);
                    break;
                }
            }

            int codUf = tab_cliente.getInt("coduffk");
            for (int i = 0; i < listaUf.size(); i++) {
                if (listaUf.get(i).getCoduf() == codUf) {
                    cbUf.setSelectedIndex(i);
                    break;
                }
            }

            int linha = tab_cliente.getRow() - 1;
            if (linha >= 0 && linha < jTableCliente.getRowCount()) {
                jTableCliente.setRowSelectionInterval(linha, linha);
            }
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void verificarBotoesNavegacao() {
        try {
            if (tab_cliente == null || (!tab_cliente.isFirst() && !tab_cliente.isLast() && tab_cliente.getRow() == 0)) {
                btnPrimeiro.setEnabled(false);
                btnAnterior.setEnabled(false);
                btnProximo.setEnabled(false);
                btnUltimo.setEnabled(false);
            } else {
                btnPrimeiro.setEnabled(!tab_cliente.isFirst());
                btnAnterior.setEnabled(!tab_cliente.isFirst());
                btnProximo.setEnabled(!tab_cliente.isLast());
                btnUltimo.setEnabled(!tab_cliente.isLast());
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
        txtCliente.setText("");
        txtRg.setText("");
        txtCpf.setText("");
        txtNumeroCasa.setText("");
        if (cbSexo.getItemCount() > 0) {
            cbSexo.setSelectedIndex(0);
        }
        if (cbCidade.getItemCount() > 0) {
            cbCidade.setSelectedIndex(0);
        }
        if (cbRua.getItemCount() > 0) {
            cbRua.setSelectedIndex(0);
        }
        if (cbBairro.getItemCount() > 0) {
            cbBairro.setSelectedIndex(0);
        }
        if (cbCep.getItemCount() > 0) {
            cbCep.setSelectedIndex(0);
        }
        if (cbUf.getItemCount() > 0) {
            cbUf.setSelectedIndex(0);
        }
    }

    public void ativaCampos() {
        txtCliente.setEditable(true);
        txtRg.setEditable(true);
        txtCpf.setEditable(true);
        txtNumeroCasa.setEditable(true);
    }

    private Cliente montarCliente() {
        if (listaSexo.isEmpty() || listaCidade.isEmpty() || listaRua.isEmpty()
                || listaBairro.isEmpty() || listaCep.isEmpty() || listaUf.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Cadastre ao menos um registro de Sexo, Cidade, Rua, Bairro, CEP e UF antes de salvar o cliente!",
                    "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }
        if (txtCliente.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Informe o nome do cliente!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return null;
        }

        Cliente cliente = new Cliente();
        cliente.setNomecliente(txtCliente.getText());
        cliente.setRg(txtRg.getText());
        cliente.setCpf(txtCpf.getText());
        cliente.setNumerocasa(txtNumeroCasa.getText());
        cliente.setSexo(listaSexo.get(cbSexo.getSelectedIndex()));
        cliente.setCidade(listaCidade.get(cbCidade.getSelectedIndex()));
        cliente.setRua(listaRua.get(cbRua.getSelectedIndex()));
        cliente.setBairro(listaBairro.get(cbBairro.getSelectedIndex()));
        cliente.setCep(listaCep.get(cbCep.getSelectedIndex()));
        cliente.setUf(listaUf.get(cbUf.getSelectedIndex()));
        return cliente;
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblCliente = new javax.swing.JLabel();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblNomeCliente = new javax.swing.JLabel();
        txtCliente = new javax.swing.JTextField();
        lblSexo = new javax.swing.JLabel();
        cbSexo = new javax.swing.JComboBox<>();
        btnCadSexo = new javax.swing.JButton();
        lblRg = new javax.swing.JLabel();
        txtRg = new javax.swing.JTextField();
        lblCpf = new javax.swing.JLabel();
        txtCpf = new javax.swing.JTextField();
        lblCep = new javax.swing.JLabel();
        cbCep = new javax.swing.JComboBox<>();
        btnCadCep = new javax.swing.JButton();
        lblRua = new javax.swing.JLabel();
        cbRua = new javax.swing.JComboBox<>();
        btnCadRua = new javax.swing.JButton();
        lblNumeroCasa = new javax.swing.JLabel();
        txtNumeroCasa = new javax.swing.JTextField();
        lblBairro = new javax.swing.JLabel();
        cbBairro = new javax.swing.JComboBox<>();
        btnCadBairro = new javax.swing.JButton();
        lblCidade = new javax.swing.JLabel();
        cbCidade = new javax.swing.JComboBox<>();
        btnCadCidade = new javax.swing.JButton();
        lblUf = new javax.swing.JLabel();
        cbUf = new javax.swing.JComboBox<>();
        btnCadUf = new javax.swing.JButton();
        btnPrimeiro = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnProximo = new javax.swing.JButton();
        btnUltimo = new javax.swing.JButton();
        btnNovo = new javax.swing.JButton();
        btnSalvar = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnApagar = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTableCliente = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Cadastro de Cliente");

        lblCliente.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        lblCliente.setForeground(new java.awt.Color(51, 51, 255));
        lblCliente.setText("CADASTRO DE CLIENTE");

        lblCodigo.setText("Código:");

        txtCodigo.setEditable(false);

        lblNomeCliente.setText("Nome do Cliente:");

        txtCliente.setEditable(false);
        txtCliente.setToolTipText("Campo do nome do Cliente");

        lblSexo.setText("Sexo:");

        btnCadSexo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadSexo.setText("");
        btnCadSexo.setToolTipText("Cadastrar Sexo");
        btnCadSexo.addActionListener(this::btnCadSexoActionPerformed);

        lblRg.setText("RG:");

        txtRg.setEditable(false);

        lblCpf.setText("CPF:");

        txtCpf.setEditable(false);

        lblCep.setText("CEP:");

        btnCadCep.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadCep.setText("");
        btnCadCep.setToolTipText("Cadastrar CEP");
        btnCadCep.addActionListener(this::btnCadCepActionPerformed);

        lblRua.setText("Rua:");

        btnCadRua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadRua.setText("");
        btnCadRua.setToolTipText("Cadastrar Rua");
        btnCadRua.addActionListener(this::btnCadRuaActionPerformed);

        lblNumeroCasa.setText("Número da Casa:");

        txtNumeroCasa.setEditable(false);

        lblBairro.setText("Bairro:");

        btnCadBairro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadBairro.setText("");
        btnCadBairro.setToolTipText("Cadastrar Bairro");
        btnCadBairro.addActionListener(this::btnCadBairroActionPerformed);

        lblCidade.setText("Cidade:");

        btnCadCidade.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadCidade.setText("");
        btnCadCidade.setToolTipText("Cadastrar Cidade");
        btnCadCidade.addActionListener(this::btnCadCidadeActionPerformed);

        lblUf.setText("UF:");

        btnCadUf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/adicionar.png"))); // NOI18N
        btnCadUf.setText("");
        btnCadUf.setToolTipText("Cadastrar UF");
        btnCadUf.addActionListener(this::btnCadUfActionPerformed);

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
        btnNovo.setToolTipText("Novo Cliente");
        btnNovo.addActionListener(this::btnNovoActionPerformed);

        btnSalvar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/salvar.png"))); // NOI18N
        btnSalvar.setText("Salvar");
        btnSalvar.setToolTipText("Salvar Cliente");
        btnSalvar.addActionListener(this::btnSalvarActionPerformed);

        btnEditar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/editar.png"))); // NOI18N
        btnEditar.setText("Editar");
        btnEditar.setToolTipText("Editar Cliente");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnApagar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/excluir.png"))); // NOI18N
        btnApagar.setText("Excluir");
        btnApagar.setToolTipText("Apagar Cliente");
        btnApagar.addActionListener(this::btnApagarActionPerformed);

        jTableCliente.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Código", "Nome", "Sexo", "RG", "CPF", "Cidade", "Rua", "Bairro", "CEP", "UF", "Nº Casa"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        jTableCliente.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTableClienteMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(jTableCliente);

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
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNomeCliente)
                            .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 350, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblSexo)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadSexo))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblRg)
                            .addComponent(txtRg, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCpf)
                            .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCep)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbCep, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadCep))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblRua)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbRua, javax.swing.GroupLayout.PREFERRED_SIZE, 265, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadRua)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblNumeroCasa)
                            .addComponent(txtNumeroCasa, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblBairro)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbBairro, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadBairro))))
                    .addGroup(layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblCidade)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbCidade, javax.swing.GroupLayout.PREFERRED_SIZE, 390, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadCidade)))
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lblUf)
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(cbUf, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(btnCadUf))))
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
                .addComponent(lblCliente)
                .addGap(232, 232, 232))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(lblCliente)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(lblNomeCliente)
                    .addComponent(lblSexo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbSexo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadSexo))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRg)
                    .addComponent(lblCpf)
                    .addComponent(lblCep))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtRg, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCpf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbCep, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadCep))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblRua)
                    .addComponent(lblNumeroCasa)
                    .addComponent(lblBairro))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbRua, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadRua)
                    .addComponent(txtNumeroCasa, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cbBairro, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadBairro))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCidade)
                    .addComponent(lblUf))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cbCidade, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadCidade)
                    .addComponent(cbUf, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCadUf))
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

    private void btnCadSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadSexoActionPerformed
        CadSexo cadSexo = new CadSexo(null, true);
        cadSexo.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadSexoActionPerformed

    private void btnCadCepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadCepActionPerformed
        CadCep cadCep = new CadCep(null, true);
        cadCep.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadCepActionPerformed

    private void btnCadRuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadRuaActionPerformed
        CadRua cadRua = new CadRua(null, true);
        cadRua.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadRuaActionPerformed

    private void btnCadBairroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadBairroActionPerformed
        CadBairro cadBairro = new CadBairro(null, true);
        cadBairro.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadBairroActionPerformed

    private void btnCadCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadCidadeActionPerformed
        CadCidade cadCidade = new CadCidade(null, true);
        cadCidade.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadCidadeActionPerformed

    private void btnCadUfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCadUfActionPerformed
        CadUf cadUf = new CadUf(null, true);
        cadUf.setVisible(true);
        carregarCombos();
    }//GEN-LAST:event_btnCadUfActionPerformed

    private void btnNovoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnNovoActionPerformed
        limparCampos();
        ativaCampos();
        txtCliente.requestFocus();
    }//GEN-LAST:event_btnNovoActionPerformed

    private void btnSalvarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalvarActionPerformed
        // se já tem código na tela, o registro já existe: atualiza em vez de criar outro
        if (!txtCodigo.getText().trim().isEmpty()) {
            btnEditarActionPerformed(evt);
            return;
        }
        Cliente cliente = montarCliente();
        if (cliente == null) {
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
            CCliente cc = new CCliente();
            cc.inserir(cliente);
            carregarDados();
        }
    }//GEN-LAST:event_btnSalvarActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
        if (txtCodigo.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Selecione um registro para editar!", "Aviso", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Cliente cliente = montarCliente();
        if (cliente == null) {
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
            cliente.setCodcliente(Integer.parseInt(txtCodigo.getText()));
            CCliente cc = new CCliente();
            cc.editar(cliente);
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
            int valor = Integer.parseInt(txtCodigo.getText());
            CCliente cc = new CCliente();
            if (!cc.remover(valor)) {
                JOptionPane.showMessageDialog(this, "Não foi possível excluir este cliente.\nEle tem vendas cadastradas. Exclua as vendas dele primeiro.", "Não foi possível excluir", JOptionPane.ERROR_MESSAGE);
            }
            carregarDados();
        }
    }//GEN-LAST:event_btnApagarActionPerformed

    private void btnPrimeiroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPrimeiroActionPerformed
        try {
            if (tab_cliente != null && tab_cliente.first()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnPrimeiroActionPerformed

    private void btnAnteriorActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAnteriorActionPerformed
        try {
            if (tab_cliente != null && !tab_cliente.isFirst() && tab_cliente.previous()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnAnteriorActionPerformed

    private void btnProximoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProximoActionPerformed
        try {
            if (tab_cliente != null && !tab_cliente.isLast() && tab_cliente.next()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnProximoActionPerformed

    private void btnUltimoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUltimoActionPerformed
        try {
            if (tab_cliente != null && tab_cliente.last()) {
                mostrarDados();
            }
            verificarBotoesNavegacao();
        } catch (SQLException ex) {
            System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }//GEN-LAST:event_btnUltimoActionPerformed

    private void jTableClienteMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTableClienteMouseClicked
        int linha = jTableCliente.getSelectedRow();
        if (linha >= 0 && tab_cliente != null) {
            try {
                if (tab_cliente.absolute(linha + 1)) {
                    mostrarDados();
                    ativaCampos();
                    verificarBotoesNavegacao();
                }
            } catch (SQLException ex) {
                System.getLogger(CadCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            }
        }
    }//GEN-LAST:event_jTableClienteMouseClicked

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

        /* Create and display the dialog */
        java.awt.EventQueue.invokeLater(new Runnable() {
            @Override
            public void run() {
                CadCliente dialog = new CadCliente(new javax.swing.JFrame(), true);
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
    private javax.swing.JButton btnCadBairro;
    private javax.swing.JButton btnCadCep;
    private javax.swing.JButton btnCadCidade;
    private javax.swing.JButton btnCadRua;
    private javax.swing.JButton btnCadSexo;
    private javax.swing.JButton btnCadUf;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnNovo;
    private javax.swing.JButton btnPrimeiro;
    private javax.swing.JButton btnProximo;
    private javax.swing.JButton btnSalvar;
    private javax.swing.JButton btnUltimo;
    private javax.swing.JComboBox<String> cbBairro;
    private javax.swing.JComboBox<String> cbCep;
    private javax.swing.JComboBox<String> cbCidade;
    private javax.swing.JComboBox<String> cbRua;
    private javax.swing.JComboBox<String> cbSexo;
    private javax.swing.JComboBox<String> cbUf;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTableCliente;
    private javax.swing.JLabel lblBairro;
    private javax.swing.JLabel lblCep;
    private javax.swing.JLabel lblCidade;
    private javax.swing.JLabel lblCliente;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblCpf;
    private javax.swing.JLabel lblNomeCliente;
    private javax.swing.JLabel lblNumeroCasa;
    private javax.swing.JLabel lblRg;
    private javax.swing.JLabel lblRua;
    private javax.swing.JLabel lblSexo;
    private javax.swing.JLabel lblUf;
    private javax.swing.JTextField txtCliente;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtCpf;
    private javax.swing.JTextField txtNumeroCasa;
    private javax.swing.JTextField txtRg;
    // End of variables declaration//GEN-END:variables
}

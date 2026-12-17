/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package view;

import javax.swing.JOptionPane;

/**
 *
 * @author Estremote
 */
public class TelaPrincipal extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(TelaPrincipal.class.getName());

    /**
     * Creates new form TelaPrincipal
     */
    public TelaPrincipal() {
        initComponents();
        setExtendedState(MAXIMIZED_BOTH); // abre maximizada
        mostrarUsuario();
        verificarPermissao();
    }

    // mostra no rodapé quem está logado
    public void mostrarUsuario() {
        if (Login.usuarioLogado != null) {
            lblUsuarioLogado.setText("Usuário: " + Login.usuarioLogado.getNomeusuario()
                    + "   |   Perfil: " + Login.usuarioLogado.getPerfil());
        }
    }

    // o vendedor só pode mexer com clientes, vendas, parcelas e relatórios
    public void verificarPermissao() {
        if (Login.usuarioLogado != null && Login.usuarioLogado.getPerfil().equals("VENDEDOR")) {
            mnuUsuarios.setEnabled(false);
            mnuSexo.setEnabled(false);
            mnuCidade.setEnabled(false);
            mnuRua.setEnabled(false);
            mnuBairro.setEnabled(false);
            mnuCep.setEnabled(false);
            mnuUf.setEnabled(false);
            mnuSituacao.setEnabled(false);
            mnuProdutos.setEnabled(false);
            btnProdutos.setEnabled(false);
            btnUsuarios.setEnabled(false);
        }
    }

    public void sair() {
        int resposta = JOptionPane.showConfirmDialog(this, "Deseja realmente sair do sistema?", "Sair",
                JOptionPane.YES_NO_OPTION, JOptionPane.QUESTION_MESSAGE);
        if (resposta == JOptionPane.YES_OPTION) {
            System.exit(0);
        }
    }

    public void trocarUsuario() {
        dispose();
        Login.usuarioLogado = null;
        Login login = new Login(null, true);
        login.setVisible(true);
        if (Login.usuarioLogado != null) {
            new TelaPrincipal().setVisible(true);
        } else {
            System.exit(0);
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jMenuBar1 = new javax.swing.JMenuBar();
        mnuArquivo = new javax.swing.JMenu();
        mnuUsuarios = new javax.swing.JMenuItem();
        mnuTrocarUsuario = new javax.swing.JMenuItem();
        jSeparator1 = new javax.swing.JPopupMenu.Separator();
        mnuSobre = new javax.swing.JMenuItem();
        mnuSair = new javax.swing.JMenuItem();
        mnuCadastros = new javax.swing.JMenu();
        mnuSexo = new javax.swing.JMenuItem();
        mnuCidade = new javax.swing.JMenuItem();
        mnuRua = new javax.swing.JMenuItem();
        mnuBairro = new javax.swing.JMenuItem();
        mnuCep = new javax.swing.JMenuItem();
        mnuUf = new javax.swing.JMenuItem();
        mnuCliente = new javax.swing.JMenuItem();
        mnuSituacao = new javax.swing.JMenuItem();
        mnuProdutos = new javax.swing.JMenu();
        mnuMarca = new javax.swing.JMenuItem();
        mnuTipo = new javax.swing.JMenuItem();
        mnuProduto = new javax.swing.JMenuItem();
        mnuVenda = new javax.swing.JMenu();
        mnuVendaProdutos = new javax.swing.JMenuItem();
        mnuBaixaParcelas = new javax.swing.JMenuItem();
        mnuRelatorios = new javax.swing.JMenu();
        mnuRelVendas = new javax.swing.JMenuItem();
        mnuRelParcelas = new javax.swing.JMenuItem();
        jToolBar1 = new javax.swing.JToolBar();
        btnClientes = new javax.swing.JButton();
        btnProdutos = new javax.swing.JButton();
        btnVendas = new javax.swing.JButton();
        btnParcelas = new javax.swing.JButton();
        jSeparator2 = new javax.swing.JToolBar.Separator();
        btnRelatorio = new javax.swing.JButton();
        btnUsuarios = new javax.swing.JButton();
        jSeparator3 = new javax.swing.JToolBar.Separator();
        btnTrocar = new javax.swing.JButton();
        btnSair = new javax.swing.JButton();
        lblFundo = new javax.swing.JLabel();
        lblUsuarioLogado = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DO_NOTHING_ON_CLOSE);
        setTitle("Fatec Jales - 2026 - Sistema de Vendas");
        addWindowListener(new java.awt.event.WindowAdapter() {
                    public void windowClosing(java.awt.event.WindowEvent evt) {
                        formWindowClosing(evt);
                    }
                });

        jToolBar1.setRollover(true);
        btnClientes.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/cliente_32.png"))); // NOI18N
        btnClientes.setText("Clientes");
        btnClientes.setToolTipText("Cadastro de Clientes");
        btnClientes.setFocusable(false);
        btnClientes.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnClientes.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnClientes.addActionListener(this::btnClientesActionPerformed);
        jToolBar1.add(btnClientes);
        btnProdutos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/produto_32.png"))); // NOI18N
        btnProdutos.setText("Produtos");
        btnProdutos.setToolTipText("Cadastro de Produtos");
        btnProdutos.setFocusable(false);
        btnProdutos.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnProdutos.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnProdutos.addActionListener(this::btnProdutosActionPerformed);
        jToolBar1.add(btnProdutos);
        btnVendas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/venda_32.png"))); // NOI18N
        btnVendas.setText("Vendas");
        btnVendas.setToolTipText("Venda de Produtos");
        btnVendas.setFocusable(false);
        btnVendas.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnVendas.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnVendas.addActionListener(this::btnVendasActionPerformed);
        jToolBar1.add(btnVendas);
        btnParcelas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/parcela_32.png"))); // NOI18N
        btnParcelas.setText("Parcelas");
        btnParcelas.setToolTipText("Controle e Baixa de Parcelas");
        btnParcelas.setFocusable(false);
        btnParcelas.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnParcelas.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnParcelas.addActionListener(this::btnParcelasActionPerformed);
        jToolBar1.add(btnParcelas);
        jToolBar1.add(jSeparator2);
        btnRelatorio.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/relatorio_32.png"))); // NOI18N
        btnRelatorio.setText("Relatório");
        btnRelatorio.setToolTipText("Relatório de Vendas por Cliente");
        btnRelatorio.setFocusable(false);
        btnRelatorio.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnRelatorio.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnRelatorio.addActionListener(this::btnRelatorioActionPerformed);
        jToolBar1.add(btnRelatorio);
        btnUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/usuario_32.png"))); // NOI18N
        btnUsuarios.setText("Usuários");
        btnUsuarios.setToolTipText("Cadastro de Usuários");
        btnUsuarios.setFocusable(false);
        btnUsuarios.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnUsuarios.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnUsuarios.addActionListener(this::btnUsuariosActionPerformed);
        jToolBar1.add(btnUsuarios);
        jToolBar1.add(jSeparator3);
        btnTrocar.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/trocar_32.png"))); // NOI18N
        btnTrocar.setText("Trocar");
        btnTrocar.setToolTipText("Trocar de Usuário");
        btnTrocar.setFocusable(false);
        btnTrocar.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnTrocar.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnTrocar.addActionListener(this::btnTrocarActionPerformed);
        jToolBar1.add(btnTrocar);
        btnSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sair_32.png"))); // NOI18N
        btnSair.setText("Sair");
        btnSair.setToolTipText("Sair do Sistema");
        btnSair.setFocusable(false);
        btnSair.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        btnSair.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        btnSair.addActionListener(this::btnSairActionPerformed);
        jToolBar1.add(btnSair);

        lblFundo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/logo.png"))); // NOI18N
        lblFundo.setText("Sistema de Vendas");
        lblFundo.setFont(new java.awt.Font("Segoe UI", 1, 30)); // NOI18N
        lblFundo.setForeground(new java.awt.Color(51, 51, 255));
        lblFundo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblFundo.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        lblFundo.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);

        lblUsuarioLogado.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/usuario.png"))); // NOI18N
        lblUsuarioLogado.setText("Usuário:");

        mnuArquivo.setText("Arquivo");

        mnuUsuarios.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_G, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuUsuarios.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/usuario.png"))); // NOI18N
        mnuUsuarios.setMnemonic('g');
        mnuUsuarios.setText("Usuários");
        mnuUsuarios.addActionListener(this::mnuUsuariosActionPerformed);
        mnuArquivo.add(mnuUsuarios);

        mnuTrocarUsuario.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_W, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuTrocarUsuario.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/trocar.png"))); // NOI18N
        mnuTrocarUsuario.setMnemonic('w');
        mnuTrocarUsuario.setText("Trocar Usuário");
        mnuTrocarUsuario.addActionListener(this::mnuTrocarUsuarioActionPerformed);
        mnuArquivo.add(mnuTrocarUsuario);

        mnuArquivo.add(jSeparator1);

        mnuSobre.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sobre.png"))); // NOI18N
        mnuSobre.setMnemonic('o');
        mnuSobre.setText("Sobre");
        mnuSobre.addActionListener(this::mnuSobreActionPerformed);
        mnuArquivo.add(mnuSobre);

        mnuSair.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_S, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuSair.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sair.png"))); // NOI18N
        mnuSair.setMnemonic('S');
        mnuSair.setText("Sair");
        mnuSair.addActionListener(this::mnuSairActionPerformed);
        mnuArquivo.add(mnuSair);

        jMenuBar1.add(mnuArquivo);

        mnuCadastros.setText("Cadastros");

        mnuSexo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_X, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuSexo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/sexo.png"))); // NOI18N
        mnuSexo.setMnemonic('x');
        mnuSexo.setText("Sexo");
        mnuSexo.addActionListener(this::mnuSexoActionPerformed);
        mnuCadastros.add(mnuSexo);

        mnuCidade.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_C, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuCidade.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/cidade.png"))); // NOI18N
        mnuCidade.setMnemonic('c');
        mnuCidade.setText("Cidade");
        mnuCidade.addActionListener(this::mnuCidadeActionPerformed);
        mnuCadastros.add(mnuCidade);

        mnuRua.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_R, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuRua.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/rua.png"))); // NOI18N
        mnuRua.setMnemonic('r');
        mnuRua.setText("Rua");
        mnuRua.addActionListener(this::mnuRuaActionPerformed);
        mnuCadastros.add(mnuRua);

        mnuBairro.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_B, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuBairro.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/bairro.png"))); // NOI18N
        mnuBairro.setMnemonic('b');
        mnuBairro.setText("Bairro");
        mnuBairro.addActionListener(this::mnuBairroActionPerformed);
        mnuCadastros.add(mnuBairro);

        mnuCep.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_P, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuCep.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/cep.png"))); // NOI18N
        mnuCep.setMnemonic('p');
        mnuCep.setText("CEP");
        mnuCep.addActionListener(this::mnuCepActionPerformed);
        mnuCadastros.add(mnuCep);

        mnuUf.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_U, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuUf.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/uf.png"))); // NOI18N
        mnuUf.setMnemonic('u');
        mnuUf.setText("UF");
        mnuUf.addActionListener(this::mnuUfActionPerformed);
        mnuCadastros.add(mnuUf);

        mnuCliente.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_L, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuCliente.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/cliente.png"))); // NOI18N
        mnuCliente.setMnemonic('l');
        mnuCliente.setText("Cliente");
        mnuCliente.addActionListener(this::mnuClienteActionPerformed);
        mnuCadastros.add(mnuCliente);

        mnuSituacao.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_Q, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuSituacao.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/situacao.png"))); // NOI18N
        mnuSituacao.setMnemonic('q');
        mnuSituacao.setText("Situação da Parcela");
        mnuSituacao.addActionListener(this::mnuSituacaoActionPerformed);
        mnuCadastros.add(mnuSituacao);

        jMenuBar1.add(mnuCadastros);

        mnuProdutos.setText("Produtos");

        mnuMarca.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_M, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuMarca.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/marca.png"))); // NOI18N
        mnuMarca.setMnemonic('m');
        mnuMarca.setText("Marca");
        mnuMarca.addActionListener(this::mnuMarcaActionPerformed);
        mnuProdutos.add(mnuMarca);

        mnuTipo.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_I, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuTipo.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/tipo.png"))); // NOI18N
        mnuTipo.setMnemonic('i');
        mnuTipo.setText("Tipo");
        mnuTipo.addActionListener(this::mnuTipoActionPerformed);
        mnuProdutos.add(mnuTipo);

        mnuProduto.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_D, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuProduto.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/produto.png"))); // NOI18N
        mnuProduto.setMnemonic('d');
        mnuProduto.setText("Produto");
        mnuProduto.addActionListener(this::mnuProdutoActionPerformed);
        mnuProdutos.add(mnuProduto);

        jMenuBar1.add(mnuProdutos);

        mnuVenda.setText("Venda");

        mnuVendaProdutos.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_V, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuVendaProdutos.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/venda.png"))); // NOI18N
        mnuVendaProdutos.setMnemonic('v');
        mnuVendaProdutos.setText("Venda de Produtos");
        mnuVendaProdutos.addActionListener(this::mnuVendaProdutosActionPerformed);
        mnuVenda.add(mnuVendaProdutos);

        mnuBaixaParcelas.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_K, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuBaixaParcelas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/parcela.png"))); // NOI18N
        mnuBaixaParcelas.setMnemonic('k');
        mnuBaixaParcelas.setText("Controle e Baixa de Parcelas");
        mnuBaixaParcelas.addActionListener(this::mnuBaixaParcelasActionPerformed);
        mnuVenda.add(mnuBaixaParcelas);

        jMenuBar1.add(mnuVenda);

        mnuRelatorios.setText("Relatórios");

        mnuRelVendas.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_O, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuRelVendas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/relatorio.png"))); // NOI18N
        mnuRelVendas.setMnemonic('o');
        mnuRelVendas.setText("Vendas por Cliente");
        mnuRelVendas.addActionListener(this::mnuRelVendasActionPerformed);
        mnuRelatorios.add(mnuRelVendas);

        mnuRelParcelas.setAccelerator(javax.swing.KeyStroke.getKeyStroke(java.awt.event.KeyEvent.VK_A, java.awt.event.InputEvent.CTRL_DOWN_MASK));
        mnuRelParcelas.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagens/parcela.png"))); // NOI18N
        mnuRelParcelas.setMnemonic('a');
        mnuRelParcelas.setText("Parcelas em Aberto");
        mnuRelParcelas.addActionListener(this::mnuRelParcelasActionPerformed);
        mnuRelatorios.add(mnuRelParcelas);

        jMenuBar1.add(mnuRelatorios);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jToolBar1, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblFundo, javax.swing.GroupLayout.DEFAULT_SIZE, 900, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(10, 10, 10)
                        .addComponent(lblUsuarioLogado))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jToolBar1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblFundo, javax.swing.GroupLayout.DEFAULT_SIZE, 420, Short.MAX_VALUE))
                .addGap(0, 0, 0)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblUsuarioLogado))
                .addGap(6, 6, 6))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void formWindowClosing(java.awt.event.WindowEvent evt) {//GEN-FIRST:event_formWindowClosing
        // TODO add your handling code here:
        sair();
    }//GEN-LAST:event_formWindowClosing

    private void mnuUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuUsuariosActionPerformed
        CadUsuario cadusuario = new CadUsuario(this, true);
        cadusuario.setVisible(true);
    }//GEN-LAST:event_mnuUsuariosActionPerformed

    private void mnuTrocarUsuarioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuTrocarUsuarioActionPerformed
        trocarUsuario();
    }//GEN-LAST:event_mnuTrocarUsuarioActionPerformed

    private void mnuSobreActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSobreActionPerformed
        JOptionPane.showMessageDialog(this, "Sistema de Vendas\n\n"
                + "Projeto Final - Programação Orientada a Objetos\n"
                + "Fatec Jales - 2026\n\n"
                + "Java + Swing + PostgreSQL (MVC)", "Sobre", JOptionPane.INFORMATION_MESSAGE);
    }//GEN-LAST:event_mnuSobreActionPerformed

    private void mnuSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSairActionPerformed
        sair();
    }//GEN-LAST:event_mnuSairActionPerformed

    private void mnuSexoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSexoActionPerformed
        CadSexo cadsexo = new CadSexo(this, true);
        cadsexo.setVisible(true);
    }//GEN-LAST:event_mnuSexoActionPerformed

    private void mnuCidadeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCidadeActionPerformed
        CadCidade cadcidade = new CadCidade(this, true);
        cadcidade.setVisible(true);
    }//GEN-LAST:event_mnuCidadeActionPerformed

    private void mnuRuaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuRuaActionPerformed
        CadRua cadrua = new CadRua(this, true);
        cadrua.setVisible(true);
    }//GEN-LAST:event_mnuRuaActionPerformed

    private void mnuBairroActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuBairroActionPerformed
        CadBairro cadbairro = new CadBairro(this, true);
        cadbairro.setVisible(true);
    }//GEN-LAST:event_mnuBairroActionPerformed

    private void mnuCepActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuCepActionPerformed
        CadCep cadcep = new CadCep(this, true);
        cadcep.setVisible(true);
    }//GEN-LAST:event_mnuCepActionPerformed

    private void mnuUfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuUfActionPerformed
        CadUf caduf = new CadUf(this, true);
        caduf.setVisible(true);
    }//GEN-LAST:event_mnuUfActionPerformed

    private void mnuClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuClienteActionPerformed
        CadCliente cadcliente = new CadCliente(this, true);
        cadcliente.setVisible(true);
    }//GEN-LAST:event_mnuClienteActionPerformed

    private void mnuSituacaoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuSituacaoActionPerformed
        CadSituacao cadsituacao = new CadSituacao(this, true);
        cadsituacao.setVisible(true);
    }//GEN-LAST:event_mnuSituacaoActionPerformed

    private void mnuMarcaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuMarcaActionPerformed
        CadMarca cadmarca = new CadMarca(this, true);
        cadmarca.setVisible(true);
    }//GEN-LAST:event_mnuMarcaActionPerformed

    private void mnuTipoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuTipoActionPerformed
        CadTipo cadtipo = new CadTipo(this, true);
        cadtipo.setVisible(true);
    }//GEN-LAST:event_mnuTipoActionPerformed

    private void mnuProdutoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuProdutoActionPerformed
        CadProduto cadproduto = new CadProduto(this, true);
        cadproduto.setVisible(true);
    }//GEN-LAST:event_mnuProdutoActionPerformed

    private void mnuVendaProdutosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuVendaProdutosActionPerformed
        CadVenda cadvenda = new CadVenda(this, true);
        cadvenda.setVisible(true);
    }//GEN-LAST:event_mnuVendaProdutosActionPerformed

    private void mnuBaixaParcelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuBaixaParcelasActionPerformed
        CadBaixaParcela cadBaixa = new CadBaixaParcela(this, true);
        cadBaixa.setVisible(true);
    }//GEN-LAST:event_mnuBaixaParcelasActionPerformed

    private void mnuRelVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuRelVendasActionPerformed
        RelVendas relvendas = new RelVendas(this, true);
        relvendas.setVisible(true);
    }//GEN-LAST:event_mnuRelVendasActionPerformed

    private void mnuRelParcelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mnuRelParcelasActionPerformed
        RelParcelas relparcelas = new RelParcelas(this, true);
        relparcelas.setVisible(true);
    }//GEN-LAST:event_mnuRelParcelasActionPerformed

    private void btnClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClientesActionPerformed
        CadCliente cadcliente = new CadCliente(this, true);
        cadcliente.setVisible(true);
    }//GEN-LAST:event_btnClientesActionPerformed

    private void btnProdutosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProdutosActionPerformed
        CadProduto cadproduto = new CadProduto(this, true);
        cadproduto.setVisible(true);
    }//GEN-LAST:event_btnProdutosActionPerformed

    private void btnVendasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVendasActionPerformed
        CadVenda cadvenda = new CadVenda(this, true);
        cadvenda.setVisible(true);
    }//GEN-LAST:event_btnVendasActionPerformed

    private void btnParcelasActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnParcelasActionPerformed
        CadBaixaParcela cadBaixa = new CadBaixaParcela(this, true);
        cadBaixa.setVisible(true);
    }//GEN-LAST:event_btnParcelasActionPerformed

    private void btnRelatorioActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRelatorioActionPerformed
        RelVendas relvendas = new RelVendas(this, true);
        relvendas.setVisible(true);
    }//GEN-LAST:event_btnRelatorioActionPerformed

    private void btnUsuariosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUsuariosActionPerformed
        CadUsuario cadusuario = new CadUsuario(this, true);
        cadusuario.setVisible(true);
    }//GEN-LAST:event_btnUsuariosActionPerformed

    private void btnTrocarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTrocarActionPerformed
        trocarUsuario();
    }//GEN-LAST:event_btnTrocarActionPerformed

    private void btnSairActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSairActionPerformed
        sair();
    }//GEN-LAST:event_btnSairActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html
         */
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

        conexao.ConectaBanco.conectaPostgreSQL();

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new TelaPrincipal().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnClientes;
    private javax.swing.JButton btnParcelas;
    private javax.swing.JButton btnProdutos;
    private javax.swing.JButton btnRelatorio;
    private javax.swing.JButton btnSair;
    private javax.swing.JButton btnTrocar;
    private javax.swing.JButton btnUsuarios;
    private javax.swing.JButton btnVendas;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPopupMenu.Separator jSeparator1;
    private javax.swing.JToolBar.Separator jSeparator2;
    private javax.swing.JToolBar.Separator jSeparator3;
    private javax.swing.JToolBar jToolBar1;
    private javax.swing.JLabel lblFundo;
    private javax.swing.JLabel lblUsuarioLogado;
    private javax.swing.JMenu mnuArquivo;
    private javax.swing.JMenuItem mnuBairro;
    private javax.swing.JMenuItem mnuBaixaParcelas;
    private javax.swing.JMenu mnuCadastros;
    private javax.swing.JMenuItem mnuCep;
    private javax.swing.JMenuItem mnuCidade;
    private javax.swing.JMenuItem mnuCliente;
    private javax.swing.JMenuItem mnuMarca;
    private javax.swing.JMenuItem mnuProduto;
    private javax.swing.JMenu mnuProdutos;
    private javax.swing.JMenu mnuRelatorios;
    private javax.swing.JMenuItem mnuRelParcelas;
    private javax.swing.JMenuItem mnuRelVendas;
    private javax.swing.JMenuItem mnuRua;
    private javax.swing.JMenuItem mnuSair;
    private javax.swing.JMenuItem mnuSexo;
    private javax.swing.JMenuItem mnuSituacao;
    private javax.swing.JMenuItem mnuSobre;
    private javax.swing.JMenuItem mnuTipo;
    private javax.swing.JMenuItem mnuTrocarUsuario;
    private javax.swing.JMenuItem mnuUf;
    private javax.swing.JMenuItem mnuUsuarios;
    private javax.swing.JMenu mnuVenda;
    private javax.swing.JMenuItem mnuVendaProdutos;
    // End of variables declaration//GEN-END:variables
}

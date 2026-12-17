/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Produto;

/**
 *
 * @author Estremote
 */
public class CProduto {
    
    private String sql_insere = "insert into produto(nomeproduto, quantidade, valor, codmarcafk, codtipofk) values (?, ?, ?, ?, ?)";
    private String sql_apaga = "delete from produto where codproduto = ?";
    private String sql_edita = "update produto set nomeproduto = ?, quantidade = ?, valor = ?, codmarcafk = ?, codtipofk = ? where codproduto = ?";
    private String sql_buscar = "select p.codproduto, p.nomeproduto, p.quantidade, p.valor, "
            + "m.nomemarca, t.nometipo, p.codmarcafk, p.codtipofk "
            + "from produto p "
            + "left join marca m on p.codmarcafk = m.codmarca "
            + "left join tipo t on p.codtipofk = t.codtipo "
            + "order by p.codproduto";
    private String sql_estoque_atual = "select quantidade from produto where codproduto = ?";
    private String sql_entrada_estoque = "update produto set quantidade = quantidade + ? where codproduto = ?";
    private String sql_saida_estoque = "update produto set quantidade = quantidade - ? where codproduto = ?";
    
    private PreparedStatement ps;
    private ResultSet tab_produto;
    
    public Produto inserir(Produto produto) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, produto.getNomeproduto());
            ps.setDouble(2, produto.getQuantidade());
            ps.setDouble(3, produto.getValor());
            ps.setInt(4, produto.getMarca().getCodmarca());
            ps.setInt(5, produto.getTipo().getCodtipo());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codproduto) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codproduto);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codproduto) {
        remover(codproduto);
    }
    
    public void editar(Produto produto) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, produto.getNomeproduto());
            ps.setDouble(2, produto.getQuantidade());
            ps.setDouble(3, produto.getValor());
            ps.setInt(4, produto.getMarca().getCodmarca());
            ps.setInt(5, produto.getTipo().getCodtipo());
            ps.setInt(6, produto.getCodproduto());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar() {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_produto = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_produto;
    }

    public double consultarEstoque(int codproduto) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_estoque_atual);
            ps.setInt(1, codproduto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("quantidade");
            }
        } catch (SQLException ex) {
            System.getLogger(CProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0;
    }

    public boolean entradaEstoque(int codproduto, double quantidade) {
        if (quantidade <= 0) {
            return false;
        }
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_entrada_estoque);
            ps.setDouble(1, quantidade);
            ps.setInt(2, codproduto);
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    public boolean saidaEstoque(int codproduto, double quantidade) {
        if (quantidade <= 0) {
            return false;
        }
        try {
            double disponivel = consultarEstoque(codproduto);
            if (disponivel < quantidade) {
                return false;
            }
            ps = ConectaBanco.con.prepareStatement(sql_saida_estoque);
            ps.setDouble(1, quantidade);
            ps.setInt(2, codproduto);
            ps.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CProduto.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Situacao;

/**
 *
 * @author Estremote
 */
public class CSituacao {

    private String sql_insere = "insert into situacao(nomesituacao) values (?)";
    private String sql_apaga = "delete from situacao where codsituacao = ?";
    private String sql_edita = "update situacao set nomesituacao = ? where codsituacao = ?";
    private String sql_buscar = "select * from situacao order by codsituacao";
    private String sql_buscar_por_nome = "select * from situacao where upper(nomesituacao) = upper(?)";

    private PreparedStatement ps;
    private ResultSet tab_situacao;

    public Situacao inserir(Situacao situacao) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, situacao.getNomesituacao());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }

    public boolean remover(int codsituacao) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codsituacao);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    public void apagar(int codsituacao) {
        remover(codsituacao);
    }

    public void editar(Situacao situacao) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, situacao.getNomesituacao());
            ps.setInt(2, situacao.getCodsituacao());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public ResultSet listar() {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_situacao = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_situacao;
    }

    public int buscarOuCriar(String nome) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar_por_nome);
            ps.setString(1, nome);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("codsituacao");
            }
            // Não existe, cria
            inserir(new Situacao(0, nome.toUpperCase()));
            rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("codsituacao");
            }
        } catch (SQLException ex) {
            System.getLogger(CSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 1;
    }

    /**
     * Garante que existam situações básicas ("ABERTA", "PAGA") caso a tabela situacao esteja vazia.
     */
    public void garantirSituacoesPadrao() {
        try {
            ResultSet rs = listar();
            if (rs != null && !rs.first()) {
                inserir(new Situacao(0, "ABERTA"));
                inserir(new Situacao(0, "PAGA"));
            }
        } catch (SQLException ex) {
            System.getLogger(CSituacao.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}

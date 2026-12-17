/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Tipo;

/**
 *
 * @author Estremote
 */
public class CTipo {
    
    private String sql_insere = "insert into tipo(nometipo) values (?)";
    private String sql_apaga = "delete from tipo where codtipo = ?";
    private String sql_edita = "update tipo set nometipo = ? where codtipo = ?";
    private String sql_buscar = "select * from tipo order by codtipo";
    private PreparedStatement ps;
    private ResultSet tab_tipo;
    
    public Tipo inserir(Tipo tipo) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, tipo.getNometipo());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codtipo) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codtipo);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CTipo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codtipo) {
        remover(codtipo);
    }
    
    public void editar(Tipo tipo) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, tipo.getNometipo());
            ps.setInt(2, tipo.getCodtipo());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CTipo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar() {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_tipo = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CTipo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_tipo;
    }
}


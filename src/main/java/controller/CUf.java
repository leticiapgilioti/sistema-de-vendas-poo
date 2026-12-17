/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Uf;

/**
 *
 * @author Estremote
 */
public class CUf {
    
    private String sql_insere = "insert into uf(nomeuf, sigla) values (?, ?)";
    private String sql_apaga = "delete from uf where coduf = ?";
    private String sql_edita = "update uf set nomeuf = ?, sigla = ? where coduf = ?";
    private String sql_buscar = "select * from uf order by coduf";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_uf;
    
    
    public Uf inserir(Uf uf){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, uf.getNomeuf());
            ps.setString(2, uf.getSigla());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int coduf) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, coduf);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CUf.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int coduf){
        remover(coduf);
    }
    
    public void editar(Uf uf){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, uf.getNomeuf());
            ps.setString(2, uf.getSigla());
            ps.setInt(3, uf.getCoduf());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CUf.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_uf = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CUf.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_uf;
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Bairro;

/**
 *
 * @author Estremote
 */
public class CBairro {
    
    private String sql_insere = "insert into bairro(nomebairro) values (?)";
    private String sql_apaga = "delete from bairro where codbairro = ?";
    private String sql_edita = "update bairro set nomebairro = ? where codbairro = ?";
    private String sql_buscar = "select * from bairro order by codbairro";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_bairro;
    
    
    public Bairro inserir(Bairro bairro){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, bairro.getNomebairro());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codbairro) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codbairro);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CBairro.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codbairro){
        remover(codbairro);
    }
    
    public void editar(Bairro bairro){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, bairro.getNomebairro());
            ps.setInt(2, bairro.getCodbairro());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CBairro.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_bairro = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CBairro.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_bairro;
    }
}


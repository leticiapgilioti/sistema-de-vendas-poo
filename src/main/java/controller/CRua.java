/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Rua;

/**
 *
 * @author Estremote
 */
public class CRua {
    
    private String sql_insere = "insert into rua(nomerua) values (?)";
    private String sql_apaga = "delete from rua where codrua = ?";
    private String sql_edita = "update rua set nomerua = ? where codrua = ?";
    private String sql_buscar = "select * from rua order by codrua";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_rua;
    
    
    public Rua inserir(Rua rua){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, rua.getNomerua());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codrua) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codrua);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CRua.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codrua){
        remover(codrua);
    }
    
    public void editar(Rua rua){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, rua.getNomerua());
            ps.setInt(2, rua.getCodrua());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CRua.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_rua = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CRua.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_rua;
    }
}


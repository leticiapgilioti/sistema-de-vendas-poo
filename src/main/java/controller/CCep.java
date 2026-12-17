/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Cep;

/**
 *
 * @author Estremote
 */
public class CCep {
    
    private String sql_insere = "insert into cep(numerocep) values (?)";
    private String sql_apaga = "delete from cep where codcep = ?";
    private String sql_edita = "update cep set numerocep = ? where codcep = ?";
    private String sql_buscar = "select * from cep order by codcep";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_cep;
    
    
    public Cep inserir(Cep cep){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, cep.getNumerocep());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codcep) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codcep);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CCep.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codcep){
        remover(codcep);
    }
    
    public void editar(Cep cep){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, cep.getNumerocep());
            ps.setInt(2, cep.getCodcep());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CCep.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_cep = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CCep.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_cep;
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Cidade;

/**
 *
 * @author Estremote
 */
public class CCidade {
    
    private String sql_insere = "insert into cidade(nomecidade) values (?)";
    private String sql_apaga = "delete from cidade where codcidade = ?";
    private String sql_edita = "update cidade set nomecidade = ? where codcidade = ?";
    private String sql_buscar = "select * from cidade order by codcidade";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_cidade;
    
    
    public Cidade inserir(Cidade cidade){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, cidade.getNomecidade());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codcidade) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codcidade);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CCidade.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codcidade){
        remover(codcidade);
    }
    
    public void editar(Cidade cidade){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, cidade.getNomecidade());
            ps.setInt(2, cidade.getCodcidade());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CCidade.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_cidade = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CCidade.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_cidade;
    }
}


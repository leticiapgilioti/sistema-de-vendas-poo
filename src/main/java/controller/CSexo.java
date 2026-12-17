/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import model.Sexo;

/**
 *
 * @author Estremote
 */
public class CSexo {
    
    private String sql_insere = "insert into sexo(nomesexo) values (?)";
    private String sql_apaga = "delete from sexo where codsexo = ?";
    private String sql_edita = "update sexo set nomesexo = ? where codsexo = ?";
    private String sql_buscar = "select * from sexo order by codsexo";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_sexo;
    
    
    public Sexo inserir(Sexo sexo){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, sexo.getNomesexo());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codsexo) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codsexo);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CSexo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codsexo){
        remover(codsexo);
    }
    
    public void editar(Sexo sexo){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, sexo.getNomesexo());
            ps.setInt(2, sexo.getCodsexo());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CSexo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_sexo = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CSexo.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_sexo;
    }
}

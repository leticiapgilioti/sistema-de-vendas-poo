/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Marca;

/**
 *
 * @author Estremote
 */
public class CMarca {
    
    private String sql_insere = "insert into marca(nomemarca) values (?)";
    private String sql_apaga = "delete from marca where codmarca = ?";
    private String sql_edita = "update marca set nomemarca = ? where codmarca = ?";
    private String sql_buscar = "select * from marca order by codmarca";
    private PreparedStatement ps;
    private ResultSet tab_marca;
    
    public Marca inserir(Marca marca) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, marca.getNomemarca());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codmarca) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codmarca);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CMarca.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codmarca) {
        remover(codmarca);
    }
    
    public void editar(Marca marca) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, marca.getNomemarca());
            ps.setInt(2, marca.getCodmarca());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CMarca.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar() {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_marca = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CMarca.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_marca;
    }
}


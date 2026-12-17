/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Usuario;


public class CUsuario {
    
    private String sql_insere = "insert into usuario(nomeusuario, login, senha, perfil) values (?, ?, md5(?), ?)";
    private String sql_apaga = "delete from usuario where codusuario = ?";
    private String sql_edita = "update usuario set nomeusuario = ?, login = ?, perfil = ? where codusuario = ?";
    private String sql_edita_senha = "update usuario set nomeusuario = ?, login = ?, senha = md5(?), perfil = ? where codusuario = ?";
    private String sql_buscar = "select codusuario, nomeusuario, login, perfil from usuario order by codusuario";
    private String sql_logar = "select * from usuario where login = ? and senha = md5(?)";
    private String sql_busca_login = "select * from usuario where login = ? and codusuario <> ?";
    
    private PreparedStatement ps;

 
    private ResultSet tab_usuario;


    public Usuario inserir(Usuario usuario){

        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, usuario.getNomeusuario());
            ps.setString(2, usuario.getLogin());
            ps.setString(3, usuario.getSenha());
            ps.setString(4, usuario.getPerfil());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL..." + ex.getMessage());
        }
        return null;
    }

    public boolean remover(int codusuario) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codusuario);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    public void editar(Usuario usuario){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            
            if (usuario.getSenha() == null || usuario.getSenha().isEmpty()) {
                ps = ConectaBanco.con.prepareStatement(sql_edita);
                ps.setString(1, usuario.getNomeusuario());
                ps.setString(2, usuario.getLogin());
                ps.setString(3, usuario.getPerfil());
                ps.setInt(4, usuario.getCodusuario());
            } else {
                ps = ConectaBanco.con.prepareStatement(sql_edita_senha);
                ps.setString(1, usuario.getNomeusuario());
                ps.setString(2, usuario.getLogin());
                ps.setString(3, usuario.getSenha());
                ps.setString(4, usuario.getPerfil());
                ps.setInt(5, usuario.getCodusuario());
            }
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_usuario = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_usuario;
    }

    
    public Usuario logar(String login, String senha){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_logar);
            ps.setString(1, login);
            ps.setString(2, senha);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Usuario u = new Usuario();
                u.setCodusuario(rs.getInt("codusuario"));
                u.setNomeusuario(rs.getString("nomeusuario"));
                u.setLogin(rs.getString("login"));
                u.setPerfil(rs.getString("perfil"));
                return u;
            }
        } catch (SQLException ex) {
            System.getLogger(CUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return null;
    }

    // verifica se já existe outro usuario com o mesmo login
    public boolean loginExiste(String login, int codusuario){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_busca_login);
            ps.setString(1, login);
            ps.setInt(2, codusuario);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (SQLException ex) {
            System.getLogger(CUsuario.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }
}

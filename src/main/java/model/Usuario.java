/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class Usuario {
    private int codusuario;
    private String nomeusuario;
    private String login;
    private String senha;
    private String perfil; // ADMINISTRADOR ou VENDEDOR

    public int getCodusuario() {
        return codusuario;
    }

    public void setCodusuario(int codusuario) {
        this.codusuario = codusuario;
    }


    public String getNomeusuario() {
        return nomeusuario;
    }

    public void setNomeusuario(String nomeusuario) {
        this.nomeusuario = nomeusuario;
    }


    public String getLogin() {
        return login;
    }


    public void setLogin(String login) {
        this.login = login;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }


    public String getPerfil() {
        return perfil;
    }

 
    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public Usuario(int codusuario, String nomeusuario, String login, String senha, String perfil){
        this.codusuario = codusuario;
        this.nomeusuario = nomeusuario;
        this.login = login;
        this.senha = senha;
        this.perfil = perfil;
    }

    public Usuario(){

    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- situacao = {codsituacao, nomesituacao}
public class Situacao {
    private int codsituacao;
    private String nomesituacao;

    public Situacao(int codsituacao, String nomesituacao) {
        this.codsituacao = codsituacao;
        this.nomesituacao = nomesituacao;
    }

    public Situacao() {
    }

    public int getCodsituacao() {
        return codsituacao;
    }

    public void setCodsituacao(int codsituacao) {
        this.codsituacao = codsituacao;
    }

    public String getNomesituacao() {
        return nomesituacao;
    }

    public void setNomesituacao(String nomesituacao) {
        this.nomesituacao = nomesituacao;
    }
}


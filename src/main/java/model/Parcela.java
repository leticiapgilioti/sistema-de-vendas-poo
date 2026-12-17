/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.sql.Date;

/**
 *
 * @author Estremote
 */

//-- parcela = {codparcela, valorparcela, datavencimento, codsituacaofk, codvendafk}
public class Parcela {
    private int codparcela;
    private double valorparcela;
    private Date datavencimento;
    private Situacao situacao;
    private Venda venda;

    public Parcela(int codparcela, double valorparcela, Date datavencimento, Situacao situacao, Venda venda) {
        this.codparcela = codparcela;
        this.valorparcela = valorparcela;
        this.datavencimento = datavencimento;
        this.situacao = situacao;
        this.venda = venda;
    }

    public Parcela() {
    }

    public int getCodparcela() {
        return codparcela;
    }

    public void setCodparcela(int codparcela) {
        this.codparcela = codparcela;
    }

    public double getValorparcela() {
        return valorparcela;
    }

    public void setValorparcela(double valorparcela) {
        this.valorparcela = valorparcela;
    }

    public Date getDatavencimento() {
        return datavencimento;
    }

    public void setDatavencimento(Date datavencimento) {
        this.datavencimento = datavencimento;
    }

    public Situacao getSituacao() {
        return situacao;
    }

    public void setSituacao(Situacao situacao) {
        this.situacao = situacao;
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }
}


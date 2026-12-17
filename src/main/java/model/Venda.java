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

//-- venda = {codvenda, codclientefk, datavenda}
public class Venda {
    private int codvenda;
    private Cliente cliente;
    private Date datavenda;

    public Venda(int codvenda, Cliente cliente, Date datavenda) {
        this.codvenda = codvenda;
        this.cliente = cliente;
        this.datavenda = datavenda;
    }

    public Venda() {
    }

    public int getCodvenda() {
        return codvenda;
    }

    public void setCodvenda(int codvenda) {
        this.codvenda = codvenda;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Date getDatavenda() {
        return datavenda;
    }

    public void setDatavenda(Date datavenda) {
        this.datavenda = datavenda;
    }
}

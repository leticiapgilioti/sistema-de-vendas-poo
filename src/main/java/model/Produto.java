/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- produto = {codproduto, nomeproduto, quantidade, valor, codmarcafk, codtipofk}
public class Produto {
    private int codproduto;
    private String nomeproduto;
    private double quantidade;
    private double valor;
    private Marca marca;
    private Tipo tipo;

    public Produto(int codproduto, String nomeproduto, double quantidade, double valor, Marca marca, Tipo tipo) {
        this.codproduto = codproduto;
        this.nomeproduto = nomeproduto;
        this.quantidade = quantidade;
        this.valor = valor;
        this.marca = marca;
        this.tipo = tipo;
    }

    public Produto() {
    }

    public int getCodproduto() {
        return codproduto;
    }

    public void setCodproduto(int codproduto) {
        this.codproduto = codproduto;
    }

    public String getNomeproduto() {
        return nomeproduto;
    }

    public void setNomeproduto(String nomeproduto) {
        this.nomeproduto = nomeproduto;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public Marca getMarca() {
        return marca;
    }

    public void setMarca(Marca marca) {
        this.marca = marca;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
}


/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- vendaproduto = {#(codvendafk, codprodutofk), quantidadev, valorv}
public class VendaProduto {
    private Venda venda;
    private Produto produto;
    private double quantidadev;
    private double valorv;

    public VendaProduto(Venda venda, Produto produto, double quantidadev, double valorv) {
        this.venda = venda;
        this.produto = produto;
        this.quantidadev = quantidadev;
        this.valorv = valorv;
    }

    public VendaProduto() {
    }

    public Venda getVenda() {
        return venda;
    }

    public void setVenda(Venda venda) {
        this.venda = venda;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public double getQuantidadev() {
        return quantidadev;
    }

    public void setQuantidadev(double quantidadev) {
        this.quantidadev = quantidadev;
    }

    public double getValorv() {
        return valorv;
    }

    public void setValorv(double valorv) {
        this.valorv = valorv;
    }

    public double getSubtotal() {
        return quantidadev * valorv;
    }
}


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
public class ItemVenda extends VendaProduto {

    public ItemVenda(Venda venda, Produto produto, double quantidadev, double valorv) {
        super(venda, produto, quantidadev, valorv);
    }

    public ItemVenda() {
    }
}

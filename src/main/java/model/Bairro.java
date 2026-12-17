/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- bairro = {codbairro, nomebairro}
public class Bairro {
    private int codbairro;
    private String nomebairro;

    
    public Bairro(int codbairro, String nomebairro){
        this.codbairro = codbairro;
        this.nomebairro = nomebairro;
    }

    public Bairro(){
        
    }
    /**
     * @return the codbairro
     */
    public int getCodbairro() {
        return codbairro;
    }

    /**
     * @param codbairro the codbairro to set
     */
    public void setCodbairro(int codbairro) {
        this.codbairro = codbairro;
    }

    /**
     * @return the nomebairro
     */
    public String getNomebairro() {
        return nomebairro;
    }

    /**
     * @param nomebairro the nomebairro to set
     */
    public void setNomebairro(String nomebairro) {
        this.nomebairro = nomebairro;
    }
    
    
}

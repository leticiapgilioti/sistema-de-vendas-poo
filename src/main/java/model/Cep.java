/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- cep ={codcep, numerocep}
public class Cep {
    private int codcep;
    private String numerocep;

    
    public Cep(int codcep, String numerocep){
        this.codcep = codcep;
        this.numerocep = numerocep;
    }

    public Cep(){
        
    }
    /**
     * @return the codcep
     */
    public int getCodcep() {
        return codcep;
    }

    /**
     * @param codcep the codcep to set
     */
    public void setCodcep(int codcep) {
        this.codcep = codcep;
    }

    /**
     * @return the numerocep
     */
    public String getNumerocep() {
        return numerocep;
    }

    /**
     * @param numerocep the numerocep to set
     */
    public void setNumerocep(String numerocep) {
        this.numerocep = numerocep;
    }
    
    
}

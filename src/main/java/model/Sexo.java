/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//--sexo={codsexo, nomesexo}
public class Sexo {
    private int codsexo;
    private String nomesexo;

    /**
     * @return the codsexo
     */
    public int getCodsexo() {
        return codsexo;
    }

    /**
     * @param codsexo the codsexo to set
     */
    public void setCodsexo(int codsexo) {
        this.codsexo = codsexo;
    }

    /**
     * @return the nomesexo
     */
    public String getNomesexo() {
        return nomesexo;
    }

    /**
     * @param nomesexo the nomesexo to set
     */
    public void setNomesexo(String nomesexo) {
        this.nomesexo = nomesexo;
    }
    
    public Sexo(int codsexo, String nomesexo){
        this.codsexo = codsexo;
        this.nomesexo = nomesexo;
    }
    
    public Sexo(){
        
    }
    
}

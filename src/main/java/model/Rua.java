/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- rua={codrua, nomerua}
public class Rua {
    private String nomerua;
    private int codrua;

    /**
     * @return the nomerua
     */
    public String getNomerua() {
        return nomerua;
    }

    /**
     * @param nomerua the nomerua to set
     */
    public void setNomerua(String nomerua) {
        this.nomerua = nomerua;
    }

    /**
     * @return the codrua
     */
    public int getCodrua() {
        return codrua;
    }

    /**
     * @param codrua the codrua to set
     */
    public void setCodrua(int codrua) {
        this.codrua = codrua;
    }
    
    public Rua(int codrua, String nomerua){
        this.codrua = codrua;
        this.nomerua = nomerua;
    }

    public Rua(){
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- uf={coduf, nomeuf, sigla}
public class Uf {
    
    private int coduf;
    private String nomeuf;
    private String sigla;
    
    public Uf(int coduf, String nomeuf, String sigla){
        this.coduf = coduf;
        this.nomeuf = nomeuf;
        this.sigla = sigla;
    }

    public Uf(){
        
    }

    /**
     * @return the coduf
     */
    public int getCoduf() {
        return coduf;
    }

    /**
     * @param coduf the coduf to set
     */
    public void setCoduf(int coduf) {
        this.coduf = coduf;
    }

    /**
     * @return the nomeuf
     */
    public String getNomeuf() {
        return nomeuf;
    }

    /**
     * @param nomeuf the nomeuf to set
     */
    public void setNomeuf(String nomeuf) {
        this.nomeuf = nomeuf;
    }

    /**
     * @return the sigla
     */
    public String getSigla() {
        return sigla;
    }

    /**
     * @param sigla the sigla to set
     */
    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
    
    
}

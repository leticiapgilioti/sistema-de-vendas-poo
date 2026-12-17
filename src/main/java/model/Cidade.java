/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//--cidade={codcidade, nomecidade}
public class Cidade {
    private int codcidade;
    private String nomecidade;

    /**
     * @return the codcidade
     */
    public int getCodcidade() {
        return codcidade;
    }

    /**
     * @param codcidade the codcidade to set
     */
    public void setCodcidade(int codcidade) {
        this.codcidade = codcidade;
    }

    /**
     * @return the nomecidade
     */
    public String getNomecidade() {
        return nomecidade;
    }

    /**
     * @param nomecidade the nomecidade to set
     */
    public void setNomecidade(String nomecidade) {
        this.nomecidade = nomecidade;
    }
    
    public Cidade(int codcidade, String nomecidade){
        this.codcidade = codcidade;
        this.nomecidade = nomecidade;
    }

    public Cidade(){
        
    }
}

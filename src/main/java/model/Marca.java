/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- marca = {codmarca, nomemarca}
public class Marca {
    private int codmarca;
    private String nomemarca;

    public Marca(int codmarca, String nomemarca) {
        this.codmarca = codmarca;
        this.nomemarca = nomemarca;
    }

    public Marca() {
    }

    public int getCodmarca() {
        return codmarca;
    }

    public void setCodmarca(int codmarca) {
        this.codmarca = codmarca;
    }

    public String getNomemarca() {
        return nomemarca;
    }

    public void setNomemarca(String nomemarca) {
        this.nomemarca = nomemarca;
    }
}


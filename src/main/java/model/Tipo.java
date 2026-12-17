/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- tipo = {codtipo, nometipo}
public class Tipo {
    private int codtipo;
    private String nometipo;

    public Tipo(int codtipo, String nometipo) {
        this.codtipo = codtipo;
        this.nometipo = nometipo;
    }

    public Tipo() {
    }

    public int getCodtipo() {
        return codtipo;
    }

    public void setCodtipo(int codtipo) {
        this.codtipo = codtipo;
    }

    public String getNometipo() {
        return nometipo;
    }

    public void setNometipo(String nometipo) {
        this.nometipo = nometipo;
    }
}


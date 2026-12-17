/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author Estremote
 */

//-- cliente = {codcliente, nomecliente, codsexofk, rg, cpf, 
//codcidadefk, codruafk, codbairrofk, codcepfk, coduffk, numerocasa}

public class Cliente {
    private int codcliente;
    private String nomecliente;
    private Sexo sexo; //codsexo, nomesexo
    private String rg;
    private String cpf;
    private Cidade cidade;
    private Rua rua;
    private Bairro bairro;
    private Cep cep;
    private Uf uf;
    private String numerocasa;
    
    public Cliente(int codcliente, String nomecliente,
                   Sexo sexo, String rg, String cpf,
                   Cidade cidade, Rua rua, Bairro bairro,
                   Cep cep, Uf uf, String numerocasa){
        this.codcliente = codcliente;
        this.nomecliente = nomecliente;
        this.sexo = sexo;
        this.rg = rg;
        this.cpf = cpf;
        this.cidade = cidade;
        this.rua = rua;
        this.bairro = bairro;
        this.cep = cep;
        this.uf = uf;
        this.numerocasa = numerocasa;
    }

    public Cliente(){
        
    }

    /**
     * @return the codcliente
     */
    public int getCodcliente() {
        return codcliente;
    }

    /**
     * @param codcliente the codcliente to set
     */
    public void setCodcliente(int codcliente) {
        this.codcliente = codcliente;
    }

    /**
     * @return the nomecliente
     */
    public String getNomecliente() {
        return nomecliente;
    }

    /**
     * @param nomecliente the nomecliente to set
     */
    public void setNomecliente(String nomecliente) {
        this.nomecliente = nomecliente;
    }

    /**
     * @return the sexo
     */
    public Sexo getSexo() {
        return sexo;
    }

    /**
     * @param sexo the sexo to set
     */
    public void setSexo(Sexo sexo) {
        this.sexo = sexo;
    }

    /**
     * @return the rg
     */
    public String getRg() {
        return rg;
    }

    /**
     * @param rg the rg to set
     */
    public void setRg(String rg) {
        this.rg = rg;
    }

    /**
     * @return the cpf
     */
    public String getCpf() {
        return cpf;
    }

    /**
     * @param cpf the cpf to set
     */
    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    /**
     * @return the cidade
     */
    public Cidade getCidade() {
        return cidade;
    }

    /**
     * @param cidade the cidade to set
     */
    public void setCidade(Cidade cidade) {
        this.cidade = cidade;
    }

    /**
     * @return the rua
     */
    public Rua getRua() {
        return rua;
    }

    /**
     * @param rua the rua to set
     */
    public void setRua(Rua rua) {
        this.rua = rua;
    }

    /**
     * @return the bairro
     */
    public Bairro getBairro() {
        return bairro;
    }

    /**
     * @param bairro the bairro to set
     */
    public void setBairro(Bairro bairro) {
        this.bairro = bairro;
    }

    /**
     * @return the cep
     */
    public Cep getCep() {
        return cep;
    }

    /**
     * @param cep the cep to set
     */
    public void setCep(Cep cep) {
        this.cep = cep;
    }

    /**
     * @return the uf
     */
    public Uf getUf() {
        return uf;
    }

    /**
     * @param uf the uf to set
     */
    public void setUf(Uf uf) {
        this.uf = uf;
    }

    /**
     * @return the numerocasa
     */
    public String getNumerocasa() {
        return numerocasa;
    }

    /**
     * @param numerocasa the numerocasa to set
     */
    public void setNumerocasa(String numerocasa) {
        this.numerocasa = numerocasa;
    }
    
    
}

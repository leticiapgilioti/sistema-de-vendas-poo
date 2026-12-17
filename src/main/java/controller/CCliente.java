/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Cliente;

/**
 *
 * @author Estremote
 */
public class CCliente {
    
    private String sql_insere = "insert into cliente(nomecliente, codsexofk, rg, cpf, codcidadefk, codruafk, codbairrofk, codcepfk, coduffk, numerocasa) values (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
    private String sql_apaga = "delete from cliente where codcliente = ?";
    private String sql_edita = "update cliente set nomecliente = ?, codsexofk = ?, rg = ?, cpf = ?, codcidadefk = ?, codruafk = ?, codbairrofk = ?, codcepfk = ?, coduffk = ?, numerocasa = ? where codcliente = ?";
    private String sql_buscar = "select c.codcliente, c.nomecliente, s.nomesexo, c.rg, c.cpf, "
            + "ci.nomecidade, r.nomerua, b.nomebairro, ce.numerocep, u.sigla, c.numerocasa, "
            + "c.codsexofk, c.codcidadefk, c.codruafk, c.codbairrofk, c.codcepfk, c.coduffk "
            + "from cliente c "
            + "left join sexo s on c.codsexofk = s.codsexo "
            + "left join cidade ci on c.codcidadefk = ci.codcidade "
            + "left join rua r on c.codruafk = r.codrua "
            + "left join bairro b on c.codbairrofk = b.codbairro "
            + "left join cep ce on c.codcepfk = ce.codcep "
            + "left join uf u on c.coduffk = u.coduf "
            + "order by c.codcliente";
    //Consultas com parâmetros
    private PreparedStatement ps;
    
    //Resultset - Tabelas
    private ResultSet tab_cliente;
    
    
    public Cliente inserir(Cliente cliente){
        
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setString(1, cliente.getNomecliente());
            ps.setInt(2, cliente.getSexo().getCodsexo());
            ps.setString(3, cliente.getRg());
            ps.setString(4, cliente.getCpf());
            ps.setInt(5, cliente.getCidade().getCodcidade());
            ps.setInt(6, cliente.getRua().getCodrua());
            ps.setInt(7, cliente.getBairro().getCodbairro());
            ps.setInt(8, cliente.getCep().getCodcep());
            ps.setInt(9, cliente.getUf().getCoduf());
            ps.setString(10, cliente.getNumerocasa());
            ps.execute();
        } catch (SQLException ex) {
            System.out.println("Erro SQL...");
        }
        return null;
    }
    
    public boolean remover(int codcliente) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codcliente);
            ps.execute();
            return true;
        } catch (SQLException ex) {
            System.getLogger(CCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
    
    public void apagar(int codcliente){
        remover(codcliente);
    }
    
    public void editar(Cliente cliente){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setString(1, cliente.getNomecliente());
            ps.setInt(2, cliente.getSexo().getCodsexo());
            ps.setString(3, cliente.getRg());
            ps.setString(4, cliente.getCpf());
            ps.setInt(5, cliente.getCidade().getCodcidade());
            ps.setInt(6, cliente.getRua().getCodrua());
            ps.setInt(7, cliente.getBairro().getCodbairro());
            ps.setInt(8, cliente.getCep().getCodcep());
            ps.setInt(9, cliente.getUf().getCoduf());
            ps.setString(10, cliente.getNumerocasa());
            ps.setInt(11, cliente.getCodcliente());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
    
    public ResultSet listar(){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_cliente = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CCliente.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_cliente;
    }
}


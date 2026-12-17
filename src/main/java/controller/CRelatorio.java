/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

/**
 *
 * @author Grupo
 */
public class CRelatorio {

    // total de vendas de cada cliente: quantidade de vendas, total e média por venda (group by)
    private String sql_vendas_cliente = "select c.codcliente, c.nomecliente, count(t.codvenda) as qtdvendas, "
            + "round(sum(t.total), 2) as totalvendido, round(avg(t.total), 2) as media "
            + "from cliente c "
            + "inner join (select v.codvenda, v.codclientefk, sum(vp.quantidadev * vp.valorv) as total "
            + "            from venda v inner join vendaproduto vp on vp.codvendafk = v.codvenda "
            + "            group by v.codvenda, v.codclientefk) t on t.codclientefk = c.codcliente "
            + "where c.nomecliente ilike ? "
            + "group by c.codcliente, c.nomecliente "
            + "order by totalvendido desc";

    private String sql_total_geral = "select coalesce(sum(vp.quantidadev * vp.valorv), 0) as total "
            + "from vendaproduto vp "
            + "inner join venda v on v.codvenda = vp.codvendafk "
            + "inner join cliente c on c.codcliente = v.codclientefk "
            + "where c.nomecliente ilike ?";

    // parcelas que ainda não foram pagas
    private String sql_parcelas = "select p.codparcela, p.codvendafk, c.nomecliente, p.valorparcela, "
            + "to_char(p.datavencimento, 'dd/mm/yyyy') as vencimento, s.nomesituacao, "
            + "case when p.datavencimento < current_date then 'VENCIDA' else 'A VENCER' end as status "
            + "from parcela p "
            + "inner join venda v on v.codvenda = p.codvendafk "
            + "inner join cliente c on c.codcliente = v.codclientefk "
            + "left join situacao s on s.codsituacao = p.codsituacaofk "
            + "where upper(s.nomesituacao) <> 'PAGA' ";

    private String sql_total_parcelas = "select coalesce(sum(p.valorparcela), 0) as total "
            + "from parcela p "
            + "left join situacao s on s.codsituacao = p.codsituacaofk "
            + "where upper(s.nomesituacao) <> 'PAGA' ";

    private PreparedStatement ps;
    private ResultSet tab_relatorio;

    public ResultSet vendasPorCliente(String nome){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_vendas_cliente, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            ps.setString(1, "%" + nome + "%");
            tab_relatorio = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CRelatorio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_relatorio;
    }

    public double totalVendido(String nome){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_total_geral);
            ps.setString(1, "%" + nome + "%");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException ex) {
            System.getLogger(CRelatorio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0;
    }

    public ResultSet parcelasEmAberto(boolean somenteVencidas){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            String sql = sql_parcelas;
            if (somenteVencidas) {
                sql = sql + "and p.datavencimento < current_date ";
            }
            sql = sql + "order by p.datavencimento";
            ps = ConectaBanco.con.prepareStatement(sql, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
            tab_relatorio = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CRelatorio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_relatorio;
    }

    public double totalEmAberto(boolean somenteVencidas){
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            String sql = sql_total_parcelas;
            if (somenteVencidas) {
                sql = sql + "and p.datavencimento < current_date";
            }
            ps = ConectaBanco.con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException ex) {
            System.getLogger(CRelatorio.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0;
    }
}

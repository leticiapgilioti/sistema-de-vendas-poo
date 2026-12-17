/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import model.Venda;

/**
 *
 * @author Estremote
 */
public class CVenda {

    private String sql_insere_venda = "insert into venda(codclientefk, datavenda) values (?, ?) returning codvenda";
    private String sql_edita_venda = "update venda set codclientefk = ?, datavenda = ? where codvenda = ?";
    private String sql_apaga_venda = "delete from venda where codvenda = ?";
    private String sql_buscar_vendas = "select v.codvenda, v.datavenda, c.nomecliente, v.codclientefk "
            + "from venda v "
            + "left join cliente c on v.codclientefk = c.codcliente "
            + "order by v.codvenda";

    private String sql_buscar_itens = "select vp.codprodutofk, p.nomeproduto, vp.valorv, vp.quantidadev, (vp.quantidadev * vp.valorv) as subtotal "
            + "from vendaproduto vp "
            + "inner join produto p on vp.codprodutofk = p.codproduto "
            + "where vp.codvendafk = ? "
            + "order by vp.codprodutofk";

    private String sql_busca_item_existente = "select quantidadev, valorv from vendaproduto where codvendafk = ? and codprodutofk = ?";
    private String sql_insere_item = "insert into vendaproduto(codvendafk, codprodutofk, quantidadev, valorv) values (?, ?, ?, ?)";
    private String sql_atualiza_item = "update vendaproduto set quantidadev = ?, valorv = ? where codvendafk = ? and codprodutofk = ?";
    private String sql_remove_item = "delete from vendaproduto where codvendafk = ? and codprodutofk = ?";
    private String sql_soma_total = "select coalesce(sum(quantidadev * valorv), 0) as total from vendaproduto where codvendafk = ?";

    private PreparedStatement ps;
    private ResultSet tab_venda;
    private ResultSet tab_itens;

    public int criarVenda(Venda venda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            Date dataVenda = venda.getDatavenda() != null
                    ? venda.getDatavenda()
                    : new Date(System.currentTimeMillis());

            ps = ConectaBanco.con.prepareStatement(sql_insere_venda);
            ps.setInt(1, venda.getCliente().getCodcliente());
            ps.setDate(2, dataVenda);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("codvenda");
            }
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return -1;
    }

    public void editarVenda(Venda venda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            Date dataVenda = venda.getDatavenda() != null
                    ? venda.getDatavenda()
                    : new Date(System.currentTimeMillis());

            ps = ConectaBanco.con.prepareStatement(sql_edita_venda);
            ps.setInt(1, venda.getCliente().getCodcliente());
            ps.setDate(2, dataVenda);
            ps.setInt(3, venda.getCodvenda());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void removerVenda(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            // Devolve todos os itens da venda ao estoque antes de excluir a venda
            CProduto cproduto = new CProduto();
            ResultSet rsItens = listarItensVenda(codvenda);
            while (rsItens != null && rsItens.next()) {
                int codProd = rsItens.getInt("codprodutofk");
                double qtd = rsItens.getDouble("quantidadev");
                cproduto.entradaEstoque(codProd, qtd);
            }

            ps = ConectaBanco.con.prepareStatement(sql_apaga_venda);
            ps.setInt(1, codvenda);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public ResultSet listarVendas() {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar_vendas, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            tab_venda = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_venda;
    }

    public ResultSet listarItensVenda(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar_itens, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setInt(1, codvenda);
            tab_itens = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_itens;
    }

    /**
     * Verifica se um produto já existe na tabela vendaproduto para a venda informada.
     * Retorna a quantidade atual (quantidadev) ou -1 se não existir.
     */
    public double buscarQuantidadeProdutoNaVenda(int codvenda, int codproduto) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_busca_item_existente);
            ps.setInt(1, codvenda);
            ps.setInt(2, codproduto);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("quantidadev");
            }
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return -1;
    }

    /**
     * Insere um novo item em vendaproduto ou altera somente a quantidade vendida (quantidadev)
     * se o produto já estiver na venda, tratando a entrada e saída de estoque no produto.
     */
    public boolean salvarOuAlterarItem(int codvenda, int codproduto, double novaQuantidade, double valorUnitario) {
        CProduto cproduto = new CProduto();
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_busca_item_existente);
            ps.setInt(1, codvenda);
            ps.setInt(2, codproduto);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Produto já está na venda (chave composta codvendafk, codprodutofk) -> altera somente quantidadev e ajusta a diferença no estoque
                double qtdAnterior = rs.getDouble("quantidadev");
                double diferenca = novaQuantidade - qtdAnterior;

                if (diferenca > 0) {
                    // Saída adicional do estoque
                    if (!cproduto.saidaEstoque(codproduto, diferenca)) {
                        return false;
                    }
                } else if (diferenca < 0) {
                    // Entrada (devolução parcial) ao estoque
                    cproduto.entradaEstoque(codproduto, Math.abs(diferenca));
                }

                PreparedStatement psUpd = ConectaBanco.con.prepareStatement(sql_atualiza_item);
                psUpd.setDouble(1, novaQuantidade);
                psUpd.setDouble(2, valorUnitario);
                psUpd.setInt(3, codvenda);
                psUpd.setInt(4, codproduto);
                psUpd.executeUpdate();
            } else {
                // Produto ainda não está na venda -> realiza saída no estoque e insere em vendaproduto
                if (!cproduto.saidaEstoque(codproduto, novaQuantidade)) {
                    return false;
                }
                PreparedStatement psIns = ConectaBanco.con.prepareStatement(sql_insere_item);
                psIns.setInt(1, codvenda);
                psIns.setInt(2, codproduto);
                psIns.setDouble(3, novaQuantidade);
                psIns.setDouble(4, valorUnitario);
                psIns.executeUpdate();
            }

            return true;
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    /**
     * Remove um item de vendaproduto e devolve sua quantidade (quantidadev) para o estoque do produto.
     */
    public boolean removerItem(int codvenda, int codproduto) {
        CProduto cproduto = new CProduto();
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_busca_item_existente);
            ps.setInt(1, codvenda);
            ps.setInt(2, codproduto);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                double qtdVendida = rs.getDouble("quantidadev");

                // Retorna a quantidade ao estoque (entrada no estoque)
                cproduto.entradaEstoque(codproduto, qtdVendida);

                PreparedStatement psDel = ConectaBanco.con.prepareStatement(sql_remove_item);
                psDel.setInt(1, codvenda);
                psDel.setInt(2, codproduto);
                psDel.executeUpdate();

                return true;
            }
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return false;
    }

    public double calcularTotalVenda(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_soma_total);
            ps.setInt(1, codvenda);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException ex) {
            System.getLogger(CVenda.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0.0;
    }
}

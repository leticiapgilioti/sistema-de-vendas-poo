/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import conexao.ConectaBanco;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import model.Parcela;

/**
 *
 * @author Estremote
 */
public class CParcela {

    private String sql_insere = "insert into parcela(valorparcela, datavencimento, codsituacaofk, codvendafk) values (?, ?, ?, ?)";
    private String sql_edita = "update parcela set valorparcela = ?, datavencimento = ?, codsituacaofk = ? where codparcela = ?";
    private String sql_atualiza_situacao = "update parcela set codsituacaofk = ? where codparcela = ?";
    private String sql_atualiza_todas_situacao = "update parcela set codsituacaofk = ? where codvendafk = ?";
    private String sql_apaga = "delete from parcela where codparcela = ?";
    private String sql_apaga_por_venda = "delete from parcela where codvendafk = ?";
    private String sql_buscar_por_venda = "select p.codparcela, p.valorparcela, p.datavencimento, s.nomesituacao, p.codsituacaofk, p.codvendafk "
            + "from parcela p "
            + "left join situacao s on p.codsituacaofk = s.codsituacao "
            + "where p.codvendafk = ? "
            + "order by p.datavencimento, p.codparcela";

    private String sql_total_por_situacao = "select coalesce(sum(p.valorparcela), 0) as total "
            + "from parcela p "
            + "inner join situacao s on p.codsituacaofk = s.codsituacao "
            + "where p.codvendafk = ? and upper(s.nomesituacao) = upper(?)";

    private String sql_total_parcelas = "select coalesce(sum(valorparcela), 0) as total from parcela where codvendafk = ?";

    private PreparedStatement ps;
    private ResultSet tab_parcela;

    public void inserir(Parcela parcela) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_insere);
            ps.setDouble(1, parcela.getValorparcela());
            ps.setDate(2, parcela.getDatavencimento());
            ps.setInt(3, parcela.getSituacao().getCodsituacao());
            ps.setInt(4, parcela.getVenda().getCodvenda());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void editar(Parcela parcela) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_edita);
            ps.setDouble(1, parcela.getValorparcela());
            ps.setDate(2, parcela.getDatavencimento());
            ps.setInt(3, parcela.getSituacao().getCodsituacao());
            ps.setInt(4, parcela.getCodparcela());
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public boolean atualizarSituacao(int codparcela, int codsituacao) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_atualiza_situacao);
            ps.setInt(1, codsituacao);
            ps.setInt(2, codparcela);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    public boolean darBaixa(int codparcela) {
        CSituacao cs = new CSituacao();
        int codPaga = cs.buscarOuCriar("PAGA");
        return atualizarSituacao(codparcela, codPaga);
    }

    public boolean estornarBaixa(int codparcela) {
        CSituacao cs = new CSituacao();
        int codAberta = cs.buscarOuCriar("ABERTA");
        return atualizarSituacao(codparcela, codAberta);
    }

    public boolean darBaixaTodas(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            CSituacao cs = new CSituacao();
            int codPaga = cs.buscarOuCriar("PAGA");
            ps = ConectaBanco.con.prepareStatement(sql_atualiza_todas_situacao);
            ps.setInt(1, codPaga);
            ps.setInt(2, codvenda);
            return ps.executeUpdate() > 0;
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }

    public void remover(int codparcela) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga);
            ps.setInt(1, codparcela);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public void removerPorVenda(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_apaga_por_venda);
            ps.setInt(1, codvenda);
            ps.executeUpdate();
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }

    public ResultSet listarPorVenda(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_buscar_por_venda, ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_UPDATABLE);
            ps.setInt(1, codvenda);
            tab_parcela = ps.executeQuery();
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return tab_parcela;
    }

    public boolean possuiParcelas(int codvenda) {
        try {
            ResultSet rs = listarPorVenda(codvenda);
            return rs != null && rs.first();
        } catch (SQLException ex) {
            return false;
        }
    }

    public double calcularTotalPago(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_total_por_situacao);
            ps.setInt(1, codvenda);
            ps.setString(2, "PAGA");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0.0;
    }

    public double calcularTotalAberto(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_total_por_situacao);
            ps.setInt(1, codvenda);
            ps.setString(2, "ABERTA");
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0.0;
    }

    public double calcularTotalParcelas(int codvenda) {
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            ps = ConectaBanco.con.prepareStatement(sql_total_parcelas);
            ps.setInt(1, codvenda);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getDouble("total");
            }
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        return 0.0;
    }

    /**
     * Gera as parcelas de uma venda dividindo o valor total pela quantidade de parcelas,
     * ajustando eventual diferença de centavos na última parcela.
     */
    public boolean gerarParcelas(int codvenda, double totalVenda, int qtdParcelas, int codsituacao, LocalDate primeiroVencimento, int intervaloDias) {
        if (qtdParcelas <= 0 || totalVenda <= 0) {
            return false;
        }
        try {
            if (ConectaBanco.con == null) {
                ConectaBanco.conectaPostgreSQL();
            }
            // Remove parcelas anteriores desta venda caso esteja reparcelando
            removerPorVenda(codvenda);

            BigDecimal totalBD = BigDecimal.valueOf(totalVenda).setScale(2, RoundingMode.HALF_UP);
            BigDecimal qtdBD = BigDecimal.valueOf(qtdParcelas);
            BigDecimal valorBase = totalBD.divide(qtdBD, 2, RoundingMode.DOWN);
            BigDecimal somaAcumulada = BigDecimal.ZERO;

            for (int i = 0; i < qtdParcelas; i++) {
                BigDecimal valorParcelaAtual;
                if (i == qtdParcelas - 1) {
                    // Última parcela absorve eventual diferença de centavos
                    valorParcelaAtual = totalBD.subtract(somaAcumulada);
                } else {
                    valorParcelaAtual = valorBase;
                    somaAcumulada = somaAcumulada.add(valorBase);
                }

                LocalDate dataVenc = primeiroVencimento.plusDays((long) i * intervaloDias);

                PreparedStatement psIns = ConectaBanco.con.prepareStatement(sql_insere);
                psIns.setDouble(1, valorParcelaAtual.doubleValue());
                psIns.setDate(2, Date.valueOf(dataVenc));
                psIns.setInt(3, codsituacao);
                psIns.setInt(4, codvenda);
                psIns.executeUpdate();
            }
            return true;
        } catch (SQLException ex) {
            System.getLogger(CParcela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
            return false;
        }
    }
}

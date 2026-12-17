/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author Estremote
 */
public class CarregaTabela {

    public void carregarTabela(JTable tabela, ResultSet rs) {
        DefaultTableModel modelo = (DefaultTableModel) tabela.getModel();
        modelo.setNumRows(0);

        if (rs == null) {
            return;
        }

        try {
            int linhaAtual = rs.getRow();
            ResultSetMetaData metaData = rs.getMetaData();
            int numColunas = metaData.getColumnCount();

            rs.beforeFirst();
            while (rs.next()) {
                Object[] linha = new Object[numColunas];
                for (int i = 1; i <= numColunas; i++) {
                    linha[i - 1] = rs.getObject(i);
                }
                modelo.addRow(linha);
            }

            if (linhaAtual > 0) {
                rs.absolute(linhaAtual);
            } else {
                rs.first();
            }
        } catch (SQLException ex) {
            System.getLogger(CarregaTabela.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}


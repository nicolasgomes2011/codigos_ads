/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import javax.swing.JComboBox;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import modelo.Produto;

/**
 *
 * @author User
 */
public class ControladorProduto {

    JTextField jTextFieldId, jTextFieldNome, jTextFieldPreco;
    JComboBox<String> jComboBoxCategoria;
    JTable jTableProduto;

    ArrayList<Produto> listaProduto = new ArrayList<>();
    DefaultTableModel defaultTableModel;

    int index = -1;

    public ControladorProduto(JTextField jTextFieldId, JTextField jTextFieldNome, JTextField jTextFieldPreco, JComboBox<String> jComboBoxCategoria, JTable jTableProduto) {
        this.jTextFieldId = jTextFieldId;
        this.jTextFieldNome = jTextFieldNome;
        this.jTextFieldPreco = jTextFieldPreco;
        this.jComboBoxCategoria = jComboBoxCategoria;
        this.jTableProduto = jTableProduto;
    }



    public void adicionar() {
        if (!validarCampos()) {
            return;
        }

        int id = gerarId();
        String nome = jTextFieldNome.getText().trim();
        String categoria = jComboBoxCategoria.getSelectedItem().toString();
        double preco = Double.parseDouble(jTextFieldPreco.getText().replace(",", "."));

        Produto produto = new Produto(id, nome, categoria, preco);
        listaProduto.add(produto);

        carregarTabelaProdutos();
        limpar();
    }

    public void editar() {
        if (index == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um produto na tabela para editar.");
            return;
        }
        if (!validarCampos()) {
            return;
        }

        int id = Integer.parseInt(jTextFieldId.getText());
        String nome = jTextFieldNome.getText().trim();
        String categoria = jComboBoxCategoria.getSelectedItem().toString();
        double preco = Double.parseDouble(jTextFieldPreco.getText().replace(",", "."));

        Produto produto = new Produto(id, nome, categoria, preco);
        listaProduto.set(index, produto);

        carregarTabelaProdutos();
        limpar();
    }

    public void excluir() {
        if (index == -1) {
            JOptionPane.showMessageDialog(null, "Selecione um produto na tabela para excluir.");
            return;
        }

        listaProduto.remove(index);

        carregarTabelaProdutos();
        limpar();
    }

    public boolean validarCampos() {
        if (jTextFieldNome.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o nome do produto.");
            return false;
        }
        if (jComboBoxCategoria.getSelectedIndex() == 0) {
            JOptionPane.showMessageDialog(null, "Selecione a categoria do produto.");
            return false;
        }
        if (jTextFieldPreco.getText().trim().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Informe o preço do produto.");
            return false;
        }

        double preco;
        try {
            preco = Double.parseDouble(jTextFieldPreco.getText().replace(",", "."));
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null, "O preço deve ser um número. Exemplo: 8,50");
            return false;
        }
        if (preco <= 0) {
            JOptionPane.showMessageDialog(null, "O preço deve ser maior que zero.");
            return false;
        }
        return true;
    }

    public void carregarTabelaProdutos() {
        defaultTableModel = (DefaultTableModel) jTableProduto.getModel();
        defaultTableModel.setRowCount(0);
        for (Produto produto : listaProduto) {
            defaultTableModel.addRow(new Object[]{produto.id, produto.nome, produto.categoria, "R$ " + String.format("%.2f", produto.preco)});
        }
    }


    public void limpar() {
        jTextFieldId.setText(gerarId() + "");
        jTextFieldNome.setText("");
        jComboBoxCategoria.setSelectedIndex(0);
        jTextFieldPreco.setText("");
        jTableProduto.clearSelection();
        index = -1;
    }

    public void selecionarProduto() {
        index = jTableProduto.getSelectedRow();
        if (index == -1) {
            return; // nada selecionado
        }

        Produto produto = listaProduto.get(index);
        jTextFieldId.setText(produto.id + "");
        jTextFieldNome.setText(produto.nome);
        jComboBoxCategoria.setSelectedItem(produto.categoria);
        jTextFieldPreco.setText(String.format("%.2f", produto.preco));
    }

    public int gerarId() {
        if (listaProduto.isEmpty()) {
            return 1;
        }
        Produto ultimo = listaProduto.get(listaProduto.size() - 1);
        return ultimo.id + 1;
    }


}

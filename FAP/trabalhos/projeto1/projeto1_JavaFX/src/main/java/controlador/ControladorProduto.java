/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.util.ArrayList;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import modelo.Produto;

/**
 *
 * @author User
 */
public class ControladorProduto {

    @FXML
    TextField textFieldId, textFieldNome, textFieldPreco;
    @FXML
    ComboBox<String> comboBoxCategoria;
    @FXML
    ListView<String> listViewProduto;

    ArrayList<Produto> listaProduto = new ArrayList<>();

    int index = -1;

    @FXML
    public void initialize() {
        comboBoxCategoria.getItems().addAll("Bebida", "Doce", "Salgado");
        limpar();
    }

    @FXML
    public void adicionar() {
        if (!validarCampos()) {
            return;
        }

        int id = gerarId();
        String nome = textFieldNome.getText().trim();
        String categoria = comboBoxCategoria.getValue();
        double preco = Double.parseDouble(textFieldPreco.getText().replace(",", "."));

        Produto produto = new Produto(id, nome, categoria, preco);
        listaProduto.add(produto);

        carregarListaProdutos();
        limpar();
    }

    @FXML
    public void editar() {
        if (index == -1) {
            mostrarMensagem("Selecione um produto na lista para editar.");
            return;
        }
        if (!validarCampos()) {
            return;
        }

        int id = Integer.parseInt(textFieldId.getText());
        String nome = textFieldNome.getText().trim();
        String categoria = comboBoxCategoria.getValue();
        double preco = Double.parseDouble(textFieldPreco.getText().replace(",", "."));

        Produto produto = new Produto(id, nome, categoria, preco);
        listaProduto.set(index, produto);

        carregarListaProdutos();
        limpar();
    }

    @FXML
    public void excluir() {
        if (index == -1) {
            mostrarMensagem("Selecione um produto na lista para excluir.");
            return;
        }

        listaProduto.remove(index);

        carregarListaProdutos();
        limpar();
    }

    public boolean validarCampos() {
        if (textFieldNome.getText().trim().isEmpty()) {
            mostrarMensagem("Informe o nome do produto.");
            return false;
        }
        if (comboBoxCategoria.getValue() == null) {
            mostrarMensagem("Selecione a categoria do produto.");
            return false;
        }
        if (textFieldPreco.getText().trim().isEmpty()) {
            mostrarMensagem("Informe o preço do produto.");
            return false;
        }

        double preco;
        try {
            preco = Double.parseDouble(textFieldPreco.getText().replace(",", "."));
        } catch (NumberFormatException e) {
            mostrarMensagem("O preço deve ser um número. Exemplo: 8,50");
            return false;
        }
        if (preco <= 0) {
            mostrarMensagem("O preço deve ser maior que zero.");
            return false;
        }
        return true;
    }

    public void carregarListaProdutos() {
        listViewProduto.getItems().clear();
        for (Produto produto : listaProduto) {
            listViewProduto.getItems().add(produto.id + " - " + produto.nome + " - " + produto.categoria + " - R$ " + String.format("%.2f", produto.preco));
        }
    }

    @FXML
    public void limpar() {
        textFieldId.setText(gerarId() + "");
        textFieldNome.setText("");
        comboBoxCategoria.getSelectionModel().clearSelection();
        textFieldPreco.setText("");
        listViewProduto.getSelectionModel().clearSelection();
        index = -1;
    }

    @FXML
    public void selecionarProduto() {
        index = listViewProduto.getSelectionModel().getSelectedIndex();
        if (index == -1) {
            return; // nada selecionado
        }

        Produto produto = listaProduto.get(index);
        textFieldId.setText(produto.id + "");
        textFieldNome.setText(produto.nome);
        comboBoxCategoria.setValue(produto.categoria);
        textFieldPreco.setText(String.format("%.2f", produto.preco));
    }

    public int gerarId() {
        if (listaProduto.isEmpty()) {
            return 1;
        }
        Produto ultimo = listaProduto.get(listaProduto.size() - 1);
        return ultimo.id + 1;
    }

    public void mostrarMensagem(String mensagem) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Atenção");
        alert.setHeaderText(null);
        alert.setContentText(mensagem);
        alert.showAndWait();
    }

}

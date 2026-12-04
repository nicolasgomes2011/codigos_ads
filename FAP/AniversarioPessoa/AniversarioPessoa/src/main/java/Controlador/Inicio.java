package Controlador;

import Modelo.Pessoa;
import java.time.LocalDate;
import java.time.Year;
import java.util.ArrayList;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JList;
import javax.swing.JTextField;

public class Inicio {
    JTextField campoAnoReferencia;
    JTextField campoId;
    JTextField campoNome;
    JTextField campoDataNascimento;
    JTextField campoIdade;
    JList<String> listaPessoas;
    JButton botaoSalvar;
    ArrayList<Pessoa> pessoas = new ArrayList<>();
    DefaultListModel<String> modeloLista = new DefaultListModel<>();

    public Inicio(JTextField campoAnoReferencia, JTextField campoId, JTextField campoNome, JTextField campoDataNascimento, JTextField campoIdade, JList<String> listaPessoas, JButton botaoSalvar) {
        this.campoAnoReferencia = campoAnoReferencia;
        this.campoId = campoId;
        this.campoNome = campoNome;
        this.campoDataNascimento = campoDataNascimento;
        this.campoIdade = campoIdade;
        this.listaPessoas = listaPessoas;
        this.botaoSalvar = botaoSalvar;

        listaPessoas.setModel(modeloLista);
        campoId.setEnabled(false);
        campoIdade.setEditable(false);
        campoAnoReferencia.setText(Integer.toString(Year.now().getValue()));

        this.limpar();
    }

    public void salvar() {
        int indice = listaPessoas.getSelectedIndex();
        if (indice >= 0) {
            this.atualizar(indice);
            return;
        }
        int id = Integer.parseInt(campoId.getText());
        String nome = campoNome.getText();
        LocalDate dataNascimento = LocalDate.parse(campoDataNascimento.getText(), Pessoa.FORMATO_DATA);
        Pessoa pessoa = new Pessoa(id, nome, dataNascimento);
        pessoas.add(pessoa);
        modeloLista.add(modeloLista.getSize(), this.formatarDados(pessoa));
        this.limpar();
    }

    public void limpar() {
        listaPessoas.clearSelection();
        campoId.setText(Integer.toString(gerarId()));
        campoNome.setText("");
        campoDataNascimento.setText("");
        campoIdade.setText("");
        campoIdade.setEnabled(false);
    }

    public void selecionarParaEdicao() {
        int indice = listaPessoas.getSelectedIndex();
        if (indice < 0) {
            return;
        }
        Pessoa pessoa = pessoas.get(indice);
        campoId.setText(Integer.toString(pessoa.id));
        campoNome.setText(pessoa.nome);
        campoDataNascimento.setText(pessoa.dataNascimento.format(Pessoa.FORMATO_DATA));
        campoIdade.setEnabled(true);
        this.calcularIdade(pessoa);
    }

    private void atualizar(int indice) {
        Pessoa pessoa = pessoas.get(indice);
        pessoa.nome = campoNome.getText();
        pessoa.dataNascimento = LocalDate.parse(campoDataNascimento.getText(), Pessoa.FORMATO_DATA);
        modeloLista.set(indice, this.formatarDados(pessoa));
        this.calcularIdade(pessoa);
    }

    private void calcularIdade(Pessoa pessoa) {
        int ano = Integer.parseInt(campoAnoReferencia.getText().trim());
        campoIdade.setText(pessoa.calcularIdadeEm(ano) + " anos");
    }

    private String formatarDados(Pessoa pessoa) {
        return pessoa.id + " - " + pessoa.nome + " (" + pessoa.dataNascimento.format(Pessoa.FORMATO_DATA) + ")";
    }

    public int gerarId() {
        if (pessoas.isEmpty()) {
            return 1;
        }
        return pessoas.get(pessoas.size() - 1).id + 1;
    }
}

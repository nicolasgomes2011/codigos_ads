package Modelo;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Pessoa {
    public static final DateTimeFormatter FORMATO_DATA = DateTimeFormatter.ofPattern("dd/MM/uuuu");

    public int id;
    public String nome;
    public LocalDate dataNascimento;

    public Pessoa(int id, String nome, LocalDate dataNascimento) {
        this.id = id;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
    }

    public int calcularIdadeEm(int anoReferencia) {
        return anoReferencia - dataNascimento.getYear();
    }
}

package com.seduc1.biblioteca.entities;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Livro {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String titulo;
    private String autor;
    private String editora;
    private String sinopese;
    private LocalDate dataLancamento;
    private String urlCapa;

    public Livro() {
    }

    public Livro(String titulo, String autor,
                 String editora, String sinopese, LocalDate dataLancamento, String urlCapa) {
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.sinopese = sinopese;
        this.dataLancamento = dataLancamento;
        this.urlCapa = urlCapa;
    }

    public Livro(int id, String titulo, String autor,
                 String editora, String sinopese, LocalDate dataLancamento, String urlCapa) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.sinopese = sinopese;
        this.dataLancamento = dataLancamento;
        this.urlCapa = urlCapa;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getSinopese() {
        return sinopese;
    }

    public void setSinopese(String sinopese) {
        this.sinopese = sinopese;
    }

    public LocalDate getDataLancamento() {
        return dataLancamento;
    }

    public void setDataLancamento(LocalDate dataLancamento) {
        this.dataLancamento = dataLancamento;
    }

    public String getUrlCapa() {
        return urlCapa;
    }

    public void setUrlCapa(String urlCapa) {
        this.urlCapa = urlCapa;
    }
}



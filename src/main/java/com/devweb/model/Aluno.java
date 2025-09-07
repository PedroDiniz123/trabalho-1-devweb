package com.devweb.model;

import javax.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "aluno")
public class Aluno {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Long id;

    @Column
    private String nome;

    @Column
    private String sobrenome;

    @Column
    private String email;

    @Column
    private String matricula;

    public Aluno() { }

    public Aluno(String nome, String sobrenome, String email, String matricula) {
        this.nome = nome;
        this.sobrenome = sobrenome;
        this.email = email;
        this.matricula = matricula;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getSobrenome() {
        return sobrenome;
    }

    public void setSobrenome(String sobrenome) {
        this.sobrenome = sobrenome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof Aluno aluno)) return false;
        return Objects.equals(getId(), aluno.getId()) && Objects.equals(getNome(), aluno.getNome()) && Objects.equals(getSobrenome(), aluno.getSobrenome()) && Objects.equals(getEmail(), aluno.getEmail()) && Objects.equals(getMatricula(), aluno.getMatricula());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getNome(), getSobrenome(), getEmail(), getMatricula());
    }

    @Override
    public String toString() {
        return "Nome: " + getNome()
                + "\nSobrenome: " + getSobrenome()
                + "\nEmail: " + getEmail()
                + "\nMatricula: " + getMatricula();
    }
}
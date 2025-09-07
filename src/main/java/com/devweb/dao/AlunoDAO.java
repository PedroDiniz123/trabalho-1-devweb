package com.devweb.dao;

import com.devweb.model.Aluno;

import javax.persistence.EntityNotFoundException;
import java.util.List;

public interface AlunoDAO {
    long inclui(Aluno aluno);
    void altera(Aluno aluno) throws EntityNotFoundException;
    void exclui(long id) throws EntityNotFoundException;
    Aluno recuperaUmAluno(long id) throws EntityNotFoundException;
    List<Aluno> recuperaAlunos();
}

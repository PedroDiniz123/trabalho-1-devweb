package com.devweb.dao.impl;

import com.devweb.dao.AlunoDAO;
import com.devweb.model.Aluno;
import com.devweb.util.FabricaDeEntityManager;

import javax.persistence.EntityManager;
import javax.persistence.EntityNotFoundException;
import javax.persistence.EntityTransaction;
import javax.persistence.TypedQuery;
import java.util.List;

public class JPAAlunoDAO implements AlunoDAO {

    @Override
    public long inclui(Aluno aluno) {
        EntityManager entityManager = null;
        EntityTransaction entityTransaction = null;

        try {
            entityManager = FabricaDeEntityManager.criarEntityManager();
            entityTransaction = entityManager.getTransaction();

            entityTransaction.begin();
            entityManager.persist(aluno);

            entityTransaction.commit();

            return aluno.getId();
        }
        catch(RuntimeException e) {
            if (entityTransaction != null) {
            entityTransaction.rollback();
           }
            throw e;
        }
        finally {
            entityManager.close();
        }
    }


    @Override
    public void altera(Aluno aluno) throws EntityNotFoundException {
        EntityManager entityManager = null;
        EntityTransaction entityTransaction = null;

        try {
            entityManager = FabricaDeEntityManager.criarEntityManager();
            entityTransaction = entityManager.getTransaction();
            entityTransaction.begin();

            entityManager.merge(aluno);

            entityTransaction.commit();
        } catch (RuntimeException e) {
            if (entityTransaction != null) {
                entityTransaction.rollback();
            }
            throw e;
        } finally {
            entityManager.close();
        }
    }

    @Override
    public void exclui(long id) throws EntityNotFoundException {
        EntityManager entityManager = null;
        EntityTransaction entityTransaction = null;
        try {
            entityManager = FabricaDeEntityManager.criarEntityManager();
            entityTransaction = entityManager.getTransaction();

            entityTransaction.begin();
            Aluno aluno = entityManager.find(Aluno.class, id);
            if (aluno != null) {
                entityManager.remove(aluno);
            }
            entityTransaction.commit();
        } catch (Exception e) {
            if (entityTransaction.isActive()) {
                entityTransaction.rollback();
            }
            e.printStackTrace();
        } finally {
            entityManager.close();
        }
    }

    @Override
    public Aluno recuperaUmAluno(long id) throws EntityNotFoundException {
        EntityManager entityManager = null;
        try {
            entityManager = FabricaDeEntityManager.criarEntityManager();
            return entityManager.find(Aluno.class, id);
        } finally {
            entityManager.close();
        }
    }

    @Override
    public List<Aluno> recuperaAlunos() {
        EntityManager entityManager = null;
        try {
            entityManager = FabricaDeEntityManager.criarEntityManager();
            String jpql = "SELECT a FROM Aluno a ORDER BY a.nome, a.sobrenome ASC";
            TypedQuery<Aluno> query = entityManager.createQuery(jpql, Aluno.class);
            return query.getResultList();
        } finally {
            entityManager.close();
        }
    }
}

package br.edu.ifsp.avaliacao1.dao;

import br.edu.ifsp.avaliacao1.modelo.Aluno;
import jakarta.persistence.EntityManager;
import jakarta.persistence.NoResultException;

import java.math.BigDecimal;
import java.util.List;

public class AlunoDao {

    private final EntityManager em;

    public AlunoDao(EntityManager em) {
        this.em = em;
    }

    public void cadastrar(Aluno aluno) {
        em.getTransaction().begin();
        em.persist(aluno);
        em.getTransaction().commit();
    }

    public Aluno buscarPorNome(String nome) {
        String jpql = "SELECT a FROM Aluno a WHERE a.nome = :nome";
        try {
            return em.createQuery(jpql, Aluno.class)
                    .setParameter("nome", nome)
                    .getSingleResult();
        } catch (NoResultException e) {
            return null;
        }
    }

    public List<Aluno> buscarTodos() {
        String jpql = "SELECT a FROM Aluno a ORDER BY a.nome";
        return em.createQuery(jpql, Aluno.class).getResultList();
    }

    public boolean excluir(String nome) {
        Aluno aluno = buscarPorNome(nome);

        if (aluno == null) {
            return false;
        }

        em.getTransaction().begin();
        em.remove(aluno);
        em.getTransaction().commit();

        return true;
    }

    public boolean alterar(String nomeAtual, String novoNome, String novoRa, String novoEmail,
                            BigDecimal novaNota1, BigDecimal novaNota2, BigDecimal novaNota3) {

        Aluno aluno = buscarPorNome(nomeAtual);

        if (aluno == null) {
            return false;
        }

        em.getTransaction().begin();

        aluno.setNome(novoNome);
        aluno.setRa(novoRa);
        aluno.setEmail(novoEmail);
        aluno.setNota1(novaNota1);
        aluno.setNota2(novaNota2);
        aluno.setNota3(novaNota3);

        em.getTransaction().commit();

        return true;
    }
}

package br.edu.ifsp.avaliacao1.modelo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Transient;

import java.math.BigDecimal;
import java.math.RoundingMode;

@Entity
@Table(name = "alunos")
public class Aluno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private String ra;
    private String email;

    private BigDecimal nota1;
    private BigDecimal nota2;
    private BigDecimal nota3;

    private static final BigDecimal LIMITE_REPROVADO = new BigDecimal("4");
    private static final BigDecimal LIMITE_APROVADO = new BigDecimal("6");

    public Aluno() {
    }

    public Aluno(String nome, String ra, String email,
                 BigDecimal nota1, BigDecimal nota2, BigDecimal nota3) {
        this.nome = nome;
        this.ra = ra;
        this.email = email;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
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

    public String getRa() {
        return ra;
    }

    public void setRa(String ra) {
        this.ra = ra;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public BigDecimal getNota1() {
        return nota1;
    }

    public void setNota1(BigDecimal nota1) {
        this.nota1 = nota1;
    }

    public BigDecimal getNota2() {
        return nota2;
    }

    public void setNota2(BigDecimal nota2) {
        this.nota2 = nota2;
    }

    public BigDecimal getNota3() {
        return nota3;
    }

    public void setNota3(BigDecimal nota3) {
        this.nota3 = nota3;
    }

    @Transient
    public BigDecimal getMedia() {
        return nota1.add(nota2).add(nota3)
                .divide(new BigDecimal("3"), 2, RoundingMode.HALF_UP);
    }

    @Transient
    public String getSituacao() {
        BigDecimal media = getMedia();

        if (media.compareTo(LIMITE_REPROVADO) < 0) {
            return "Reprovado";
        } else if (media.compareTo(LIMITE_APROVADO) < 0) {
            return "Recuperação";
        } else {
            return "Aprovado";
        }
    }

    @Override
    public String toString() {
        return "Aluno{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", ra='" + ra + '\'' +
                ", email='" + email + '\'' +
                ", nota1=" + nota1 +
                ", nota2=" + nota2 +
                ", nota3=" + nota3 +
                '}';
    }
}

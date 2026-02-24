package dev.pdroninja.springbootcursofiasco.ninja.model;

import dev.pdroninja.springbootcursofiasco.missoes.model.Missoes;
import jakarta.persistence.*;


@Entity // transforma uma classe em uma entidade do BD
@Table(name = "tb_cadastro")
public class Ninja {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String email;
    private Integer idade; // eu  ja tinha colocado como privados porem criei um comentario pra utilizar o git amend
    @ManyToOne
    @JoinColumn(name = "missoes_id")
    private Missoes missoes;

    public Ninja() {
    }

    public Ninja(String name, String email, Integer idade) {
        this.name = name;
        this.email = email;
        this.idade = idade;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }
}

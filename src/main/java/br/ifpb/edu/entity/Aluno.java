package br.ifpb.edu.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "TB_ALUNO")
public class Aluno implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String nome;
    private String email;

    @OneToOne(cascade = CascadeType.ALL, orphanRemoval = true)
    private DadosPessoais dados;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public DadosPessoais getDados() { return dados; }
    public void setDados(DadosPessoais dados) { this.dados = dados; }
}

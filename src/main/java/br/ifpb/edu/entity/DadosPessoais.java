package br.ifpb.edu.entity;

import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "TB_DADOS")
public class DadosPessoais implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String cpf;
    private String rg;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public String getRg() { return rg; }
    public void setRg(String rg) { this.rg = rg; }
}

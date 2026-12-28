package projeto.integrador.models;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "profissional")
public class Profissional {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Integer id;


    @Column(name = "descricao")
    private String descricao;


    @Column(name = "formacao")
    private String formacao;


    @Column(name = "experiencia")
    private String experiencia;


    @Column(name = "nota_media", nullable = false)
    private Double notaMedia = 0.0;


    @Column(name = "total_avaliacoes", nullable = false)
    private Integer totalAvaliacoes = 0;


    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "usuario_id")
    @JsonBackReference
    private Usuario usuario;


    public Profissional() {
    }


    public Profissional(Integer id, String descricao, String formacao,
            String experiencia, Double notaMedia,
            Integer totalAvaliacoes, Usuario usuario) {

        this.id = id;
        this.descricao = descricao;
        this.formacao = formacao;
        this.experiencia = experiencia;
        this.notaMedia = notaMedia;
        this.totalAvaliacoes = totalAvaliacoes;
        this.usuario = usuario;
    }


    public Integer getId() {
        return id;
    }


    public void setId(Integer id) {
        this.id = id;
    }


    public String getDescricao() {
        return descricao;
    }


    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }


    public String getFormacao() {
        return formacao;
    }


    public void setFormacao(String formacao) {
        this.formacao = formacao;
    }


    public String getExperiencia() {
        return experiencia;
    }


    public void setExperiencia(String experiencia) {
        this.experiencia = experiencia;
    }


    public Double getNotaMedia() {
        return notaMedia;
    }


    public void setNotaMedia(Double notaMedia) {
        this.notaMedia = notaMedia;
    }


    public Integer getTotalAvaliacoes() {
        return totalAvaliacoes;
    }


    public void setTotalAvaliacoes(Integer totalAvaliacoes) {
        this.totalAvaliacoes = totalAvaliacoes;
    }


    public Usuario getUsuario() {
        return usuario;
    }


    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
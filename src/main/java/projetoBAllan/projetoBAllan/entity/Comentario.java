package projetoBAllan.projetoBAllan.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "comentario") // Boa prática: define o nome exato da tabela
public class Comentario {

    @Id // <--- ESSENCIAL: Marca este campo como a Chave Primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // <--- ESSENCIAL: Configura auto-incremento (ideal para MySQL)
    @Column(name = "comentario_id")
    private Integer comentario_id; // Tipo Integer ou Long é padrão para IDs

    @Column(name = "comentario_texto")
    private String texto;

    @Column(name = "usuario_id")
    private Integer usuarioId;

    @Column(name = "post_id")
    private Integer postId;

    // Construtor Padrão (Requerido pelo JPA)
    public Comentario() {
    }

    // Construtor com campos (útil para criar novos registros)
    public Comentario(String texto) {
        this.texto = texto;
    }

    // Getters e Setters para o ID
    public Integer getComentario_id() {
        return comentario_id;
    }

    public void setComentario_id(Integer comentario_id) {
        this.comentario_id = comentario_id;
    }

    // Getters e Setters para o Texto
    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }

    public Integer getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Integer usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Integer getPostId() {
        return postId;
    }

    public void setPostId(Integer postId) {
        this.postId = postId;
    }
}
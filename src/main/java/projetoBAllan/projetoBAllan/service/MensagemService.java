// MensagemService.java

package projetoBAllan.projetoBAllan.service;

import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // <-- IMPORTANTE
import projetoBAllan.projetoBAllan.dto.Mensagem;
import projetoBAllan.projetoBAllan.entity.Comentario;
import projetoBAllan.projetoBAllan.repository.MensagemRepository;

@Service
public class MensagemService {

    @Autowired
    private MensagemRepository mensagemRepository;
    @Transactional
    @RabbitListener(queues = "filaallan")
    public void receberEMsalvarMensagem(Mensagem mensagem){ // Nome do método corrigido

        // 1. Loga a mensagem recebida (usando o DTO 'Mensagem')
        System.out.println("Mensagem Recebida: " + mensagem.getComentarioTexto());
        System.out.println(mensagem);

        // 2. Cria a Entidade a partir do DTO
        String textoDoComentario = mensagem.getComentarioTexto(); // Assumindo o getter
        Comentario novoComentario = new Comentario(textoDoComentario);

        if (mensagem!=null){
            novoComentario.setPostId(1);
            novoComentario.setUsuarioId(1);
            mensagemRepository.save(novoComentario);
        }

        /*
        try {
            // 3. CHAMA O BANCO DE DADOS (Persistência)
            mensagemRepository.save(novoComentario);
            System.out.println("Comentário salvo no banco de dados com sucesso!");

        } catch (Exception e) {
            // Se houver erro no DB (ex: timeout), o @Transactional fará o rollback
            System.err.println("Erro ao salvar o comentário: " + e.getMessage());
            // O RabbitMQ tentará reenviar esta mensagem
        }*/

    }


    @Transactional // <--- Adicione/confirme esta anotação aqui
    public Comentario salvarComentario(String texto) {
        Comentario novoComentario = new Comentario(texto);
        return mensagemRepository.save(novoComentario);
    }
}
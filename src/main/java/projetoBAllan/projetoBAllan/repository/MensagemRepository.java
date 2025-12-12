package projetoBAllan.projetoBAllan.repository;

import projetoBAllan.projetoBAllan.entity.Comentario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MensagemRepository extends JpaRepository<Comentario, Integer> {
}

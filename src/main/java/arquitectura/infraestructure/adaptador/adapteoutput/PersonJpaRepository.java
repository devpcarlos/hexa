package arquitectura.infraestructure.adaptador.adapteoutput;

import arquitectura.infraestructure.entity.PersonEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonJpaRepository extends JpaRepository<PersonEntity, Long> {
}

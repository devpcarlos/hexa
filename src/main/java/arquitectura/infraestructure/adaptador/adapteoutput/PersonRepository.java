package arquitectura.infraestructure.adaptador.adapteoutput;

import arquitectura.app.port.Output;
import arquitectura.domain.Person;
import arquitectura.infraestructure.entity.PersonEntity;
import arquitectura.infraestructure.mapper.MapperPerson;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class PersonRepository implements Output {

    private final PersonJpaRepository personJpaRepository;
    private final MapperPerson mapperPerson;

    public PersonRepository(PersonJpaRepository personJpaRepository, MapperPerson mapperPerson) {
        this.personJpaRepository = personJpaRepository;
        this.mapperPerson = mapperPerson;
    }

    @Override
    public Person save(Person person) {
        // Convert domain object to entity
        PersonEntity entity = mapperPerson.toEntity(person);
        // Save entity and convert result back to domain
        PersonEntity savedEntity = personJpaRepository.save(entity);
        return mapperPerson.toDomain(savedEntity);
    }

    @Override
    public List<Person> findAll() {
        // Get all entities and convert to domain objects
        return personJpaRepository.findAll().stream()
                .map(mapperPerson::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(Long id) {
        personJpaRepository.deleteById(id);
    }


}

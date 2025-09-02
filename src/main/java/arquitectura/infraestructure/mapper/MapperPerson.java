package arquitectura.infraestructure.mapper;

import arquitectura.domain.Person;
import arquitectura.infraestructure.entity.PersonEntity;
import org.springframework.stereotype.Component;

@Component
public class MapperPerson {

    public Person toDomain(PersonEntity entity) {
        if (entity == null) {
            return null;
        }

        return Person.builder()
                .name(entity.getName())
                .lastName(entity.getLastName())
                .email(entity.email)
                .city(entity.city)
                .country(entity.country)
                .build();
    }

    // Convert from Domain to Entity
    public PersonEntity toEntity(Person person) {
        if (person == null) {
            return null;
        }

      return   PersonEntity.builder()
                .name(person.getName())
                .lastName(person.getLastName())
                .email(person.getEmail())
                .email(person.getEmail())
                .city(person.getCity())
                .country(person.getCountry())
                .build();
    }

}

package arquitectura.app.port;

import arquitectura.domain.Person;

import java.util.List;

public interface Output {
    Person save(Person person);
    List<Person> findAll();
    void delete(Long id);

}

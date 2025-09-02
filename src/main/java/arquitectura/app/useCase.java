package arquitectura.app;

import arquitectura.domain.Person;

import java.util.List;

public interface useCase {
    List<Person> findAll();
    public Person save(Person person);
    public Person update(Person person, Long id);
    public void delete(Long id);
}

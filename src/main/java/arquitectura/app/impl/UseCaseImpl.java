package arquitectura.app.impl;

import arquitectura.app.port.Output;
import arquitectura.app.useCase;
import arquitectura.domain.Person;
import org.springframework.stereotype.Service;

import java.util.List;

public class UseCaseImpl implements useCase {
    
    private final Output personRepository;
    
    public UseCaseImpl(Output personRepository) {
        this.personRepository = personRepository;
    }
    
    @Override
    public List<Person> findAll() {
        return personRepository.findAll();
    }
    
    @Override
    public Person save(Person person) {
        // Validación adicional en la capa de aplicación
        validatePersonNotNull(person);
        
        // Las validaciones internas de los campos ya están en el dominio
        // La entidad Person validará sus propios campos
        
        return personRepository.save(person);
    }
    
    @Override
    public Person update(Person person, Long id) {
        // Validaciones adicionales en la capa de aplicación
        validatePersonNotNull(person);
        validateIdNotNull(id);
        
        // Asegurarse que el ID sea el correcto
        person.setId(id);
        
        return personRepository.save(person);
    }
    
    @Override
    public void delete(Long id) {
        validateIdNotNull(id);
        personRepository.delete(id);
    }
    
    // Métodos de validación de la capa de aplicación
    private void validatePersonNotNull(Person person) {
        if (person == null) {
            throw new IllegalArgumentException("La persona no puede ser nula");
        }
    }
    
    private void validateIdNotNull(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("El ID no puede ser nulo");
        }
    }
}

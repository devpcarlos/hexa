package arquitectura.infraestructure.web;

import arquitectura.app.useCase;
import arquitectura.domain.Person;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/person")
public class PersonController {

    private final useCase personUseCase;

    public PersonController(useCase personUseCase) {
        this.personUseCase = personUseCase;
    }

    @GetMapping
    public ResponseEntity<List<Person>> getAllPersons() {
           List<Person> persons = personUseCase.findAll();
        return new ResponseEntity<>(persons, HttpStatus.OK);
    }


    @PostMapping
    public ResponseEntity<Person> createPerson(@RequestBody Person requestPerson) {
        Person person = personUseCase.save(requestPerson);
        return new ResponseEntity<>(person, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Person> updatePerson(
            @PathVariable Long id,
            @RequestBody Person requestPerson) {
     return null;
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePerson(@PathVariable Long id) {
        personUseCase.delete(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}

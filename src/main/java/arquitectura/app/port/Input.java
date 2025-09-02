package arquitectura.app.port;

import arquitectura.app.useCase;
import arquitectura.domain.Person;

import java.util.List;

public class Input implements useCase {

    public final Output output;

    public Input(Output output) {
        this.output = output;
    }

    @Override
    public List<Person> findAll() {
        return output.findAll();
    }

    @Override
    public Person save(Person person) {
        return output.save(person);
    }

    @Override
    public Person update(Person person, Long id) {
        return output.save(person);
    }

    @Override
    public void delete(Long id) {
        output.delete(id);

    }
}

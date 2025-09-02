package arquitectura.domain;

public class Person {

    private Long id;
    private String name;
    private String lastName;
    private String email;
    private String city;
    private String country;

    public Person( Long id, String name, String lastName, String city, String email, String country) {
        // Validaciones de dominio
        validateName(name);
        validateLastName(lastName);
        validateEmail(email);
        validateCity(city);
        validateCountry(country);

        this.name = name;
        this.id = id;
        this.lastName = lastName;
        this.city = city;
        this.email = email;
        this.country = country;
    }

    public static PersonBuilder builder() {
        return new PersonBuilder();
    }

    // Métodos de validación de dominio
    private void validateName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o vacío");
        }
    }

    private void validateLastName(String lastName) {
        if (lastName == null || lastName.trim().isEmpty()) {
            throw new IllegalArgumentException("El apellido no puede ser nulo o vacío");
        }
    }

    private void validateEmail(String email) {
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("El email no puede ser nulo o vacío");
        }
        // Validación básica de formato de email
        if (!email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
            throw new IllegalArgumentException("El formato del email no es válido");
        }
    }

    private void validateCity(String city) {
        if (city == null || city.trim().isEmpty()) {
            throw new IllegalArgumentException("La ciudad no puede ser nula o vacía");
        }
    }

    private void validateCountry(String country) {
        if (country == null || country.trim().isEmpty()) {
            throw new IllegalArgumentException("El país no puede ser nulo o vacío");
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        validateName(name);
        this.name = name;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        validateLastName(lastName);
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        validateEmail(email);
        this.email = email;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        validateCountry(country);
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        validateCity(city);
        this.city = city;
    }

    public static class PersonBuilder {
        private Long id;
        private String name;
        private String lastName;
        private String email;
        private String city;
        private String country;

        PersonBuilder() {
        }

        public PersonBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public PersonBuilder name(String name) {
            this.name = name;
            return this;
        }

        public PersonBuilder lastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public PersonBuilder email(String email) {
            this.email = email;
            return this;
        }

        public PersonBuilder city(String city) {
            this.city = city;
            return this;
        }

        public PersonBuilder country(String country) {
            this.country = country;
            return this;
        }

        public Person build() {
            return new Person(this.id, this.name, this.lastName, this.email, this.city, this.country);
        }

        public String toString() {
            return "Person.PersonBuilder(id=" + this.id + ", name=" + this.name + ", lastName=" + this.lastName + ", email=" + this.email + ", city=" + this.city + ", country=" + this.country + ")";
        }
    }
}

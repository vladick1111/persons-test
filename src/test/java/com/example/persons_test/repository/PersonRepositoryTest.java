package com.example.persons_test.repository;

import com.example.persons_test.model.Person;
import com.example.persons_test.model.Role;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
class PersonRepositoryTest {

    @Autowired
    private PersonRepository personRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Test
    void testSavePerson() {
        Role role = roleRepository.save(new Role("Разработчик"));
        Person person = new Person("Иван", "Иванов", "+7(999)123-45-67", "ivan@mail.ru", role);
        Person saved = personRepository.save(person);

        assertNotNull(saved.getId());
        assertEquals("Иван", saved.getFirstName());
        assertEquals("Иванов", saved.getLastName());
        assertEquals(role.getId(), saved.getRole().getId());
    }

    @Test
    void testFindByLastName() {
        Role role = roleRepository.save(new Role("Менеджер"));
        personRepository.save(new Person("Петр", "Петров", "+7(999)234-56-78", "petr@mail.ru", role));

        var persons = personRepository.findByLastName("Петров");

        assertEquals(1, persons.size());
        assertEquals("Петр", persons.get(0).getFirstName());
    }

    @Test
    void testFindByRoleId() {
        Role role1 = roleRepository.save(new Role("Директор"));
        Role role2 = roleRepository.save(new Role("Бухгалтер"));

        personRepository.save(new Person("Анна", "Сидорова", "+7(999)345-67-89", "anna@mail.ru", role1));
        personRepository.save(new Person("Мария", "Кузнецова", "+7(999)456-78-90", "maria@mail.ru", role2));

        var directors = personRepository.findByRoleId(role1.getId());

        assertEquals(1, directors.size());
        assertEquals("Анна", directors.get(0).getFirstName());
    }
}
package com.example.persons_test.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.example.persons_test.model.Role;

@SpringBootTest
@Transactional
class RoleRepositoryTest {

    @Autowired
    private RoleRepository roleRepository;

    @Test
    void testSaveRole() {
        Role role = new Role("Разработчик");
        Role saved = roleRepository.save(role);

        assertNotNull(saved.getId());
        assertEquals("Разработчик", saved.getName());
    }

    @Test
    void testFindByName() {
        roleRepository.save(new Role("Менеджер"));

        Optional<Role> found = roleRepository.findByName("Менеджер");

        assertTrue(found.isPresent());
        assertEquals("Менеджер", found.get().getName());
    }

    @Test
    void testFindAll() {
        roleRepository.save(new Role("Директор"));
        roleRepository.save(new Role("Бухгалтер"));

        var roles = roleRepository.findAll();

        assertEquals(2, roles.size());
    }

    @Test
    void testDeleteRole() {
        Role role = roleRepository.save(new Role("Тестировщик"));
        Long id = role.getId();

        roleRepository.deleteById(id);
        Optional<Role> deleted = roleRepository.findById(id);

        assertFalse(deleted.isPresent());
    }
}
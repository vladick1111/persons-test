package com.example.persons_test.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RoleTest {

    @Test
    void testRoleCreation() {
        Role role = new Role("Разработчик");
        assertEquals("Разработчик", role.getName());
    }

    @Test
    void testRoleId() {
        Role role = new Role(1L, "Менеджер");
        assertEquals(1L, role.getId());
        assertEquals("Менеджер", role.getName());
    }
}
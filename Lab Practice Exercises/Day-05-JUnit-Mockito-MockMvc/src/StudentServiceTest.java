package com.klu.lab.day05;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.when;

class StudentServiceTest {
    @Test
    void findByIdReturnsExpectedName() {
        StudentRepository repo = Mockito.mock(StudentRepository.class);
        Student s = new Student();
        s.setName("Lokesh Babu");
        when(repo.findById(1L)).thenReturn(Optional.of(s));
        assertEquals("Lokesh Babu", repo.findById(1L).orElseThrow().getName());
    }
}

package com.sms.student;
import com.sms.student.kafka.StudentEventProducer;
import com.sms.student.model.Student;
import com.sms.student.repository.StudentRepository;
import com.sms.student.service.StudentService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class StudentServiceTest {
    @Mock StudentRepository repo;
    @Mock StudentEventProducer producer;
    @InjectMocks StudentService service;

    @Test
    void createStudentPublishesKafkaEvent() {
        Student s = new Student();
        s.setRollNumber("2300030884");
        s.setName("Lokesh Babu");
        when(repo.save(any(Student.class))).thenReturn(s);

        Student saved = service.create(s);
        assertEquals("2300030884", saved.getRollNumber());
        verify(producer).publish("2300030884", "STUDENT_REGISTERED", "Lokesh Babu");
    }
}

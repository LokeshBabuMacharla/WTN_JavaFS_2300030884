package com.sms.course;
import com.sms.course.model.Course;
import com.sms.course.repository.CourseRepository;
import com.sms.course.service.CourseService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CourseServiceTest {
    @Mock CourseRepository repo;
    @InjectMocks CourseService service;

    @Test
    void findAllReturnsCourses() {
        Course c = new Course();
        c.setCode("CS301");
        when(repo.findAll()).thenReturn(List.of(c));
        assertEquals(1, service.findAll().size());
    }
}

package com.sms.marks;
import com.sms.marks.model.MarksRecord;
import com.sms.marks.repository.MarksRepository;
import com.sms.marks.service.MarksService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class MarksServiceTest {
    @Mock MarksRepository repo;
    @Mock RestTemplate restTemplate;
    @InjectMocks MarksService service;

    @Test
    void createComputesGradeAutomatically() {
        MarksRecord m = new MarksRecord();
        m.setScore(92);
        when(repo.save(any(MarksRecord.class))).thenAnswer(i -> i.getArgument(0));
        assertEquals("A+", service.create(m).getGrade());
    }
}

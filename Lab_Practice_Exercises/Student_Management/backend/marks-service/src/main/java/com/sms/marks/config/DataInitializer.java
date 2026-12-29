package com.sms.marks.config;
import com.sms.marks.model.MarksRecord;
import com.sms.marks.repository.MarksRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {
    @Bean
    CommandLineRunner seedMarks(MarksRepository repo) {
        return args -> {
            if (repo.count() == 0) {
                repo.save(mk("2300030884", "Macharla Lokesh Babu", "CS301", 94, "A+"));
                repo.save(mk("2300030884", "Macharla Lokesh Babu", "CS302", 91, "A+"));
                repo.save(mk("2300030101", "Ananya Reddy", "CS301", 88, "A"));
                repo.save(mk("2300030205", "Karthik Varma", "CS303", 79, "B"));
            }
        };
    }
    private MarksRecord mk(String roll, String name, String code, int score, String grade) {
        MarksRecord m = new MarksRecord();
        m.setRollNumber(roll); m.setStudentName(name); m.setCourseCode(code);
        m.setScore(score); m.setGrade(grade);
        return m;
    }
}

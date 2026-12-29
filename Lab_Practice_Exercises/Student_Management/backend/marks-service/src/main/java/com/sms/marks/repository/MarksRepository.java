package com.sms.marks.repository;
import com.sms.marks.model.MarksRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface MarksRepository extends JpaRepository<MarksRecord, Long> {
    List<MarksRecord> findByRollNumber(String rollNumber);
}

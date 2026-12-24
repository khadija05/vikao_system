package com.vikao.repository;
import com.vikao.model.Meeting;import java.util.List;import org.springframework.data.jpa.repository.JpaRepository;
public interface MeetingRepo extends JpaRepository<Meeting,Long>{List<Meeting> findByFamilyId(Long f);}

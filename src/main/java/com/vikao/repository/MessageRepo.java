package com.vikao.repository;
import com.vikao.model.Message;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface MessageRepo extends JpaRepository<Message,Long>{List<Message> findByFamilyIdOrderByIdDesc(Long familyId);}

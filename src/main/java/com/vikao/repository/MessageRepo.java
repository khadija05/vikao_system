package com.vikao.repository;
import com.vikao.model.Message;import java.util.List;import org.springframework.data.jpa.repository.JpaRepository;
public interface MessageRepo extends JpaRepository<Message,Long>{List<Message> findByFamilyIdOrderByIdDesc(Long f);}

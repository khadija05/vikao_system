package com.vikao.repository;
import com.vikao.model.Member;import java.util.List;import org.springframework.data.jpa.repository.JpaRepository;
public interface MemberRepo extends JpaRepository<Member,Long>{
Member findByPhone(String p);List<Member> findByFamilyId(Long f);long countByFamilyId(Long f);}

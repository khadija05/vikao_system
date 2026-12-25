package com.vikao.repository;
import com.vikao.model.Member;import org.springframework.data.jpa.repository.JpaRepository;import java.util.List;
public interface MemberRepo extends JpaRepository<Member,Long>{
Member findByPhone(String phone);List<Member> findByFamilyId(Long familyId);
long countByFamilyId(Long familyId);}

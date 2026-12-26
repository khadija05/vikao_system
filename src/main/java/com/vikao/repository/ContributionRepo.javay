package com.vikao.repository;
import com.vikao.model.Contribution;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface ContributionRepo extends JpaRepository<Contribution,Long>{
List<Contribution> findByFamilyId(Long familyId);
Contribution findByFamilyIdAndMemberIdAndMonthAndName(Long familyId,Long memberId,String month,String name);
}

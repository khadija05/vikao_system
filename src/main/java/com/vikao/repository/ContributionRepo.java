package com.vikao.repository;
import com.vikao.model.Contribution;import java.util.List;import org.springframework.data.jpa.repository.JpaRepository;
public interface ContributionRepo extends JpaRepository<Contribution,Long>{List<Contribution> findByFamilyId(Long f);}

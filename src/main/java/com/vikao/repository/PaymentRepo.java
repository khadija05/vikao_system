package com.vikao.repository;
import com.vikao.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PaymentRepo extends JpaRepository<Payment,Long>{
List<Payment> findByFamilyId(Long familyId);}

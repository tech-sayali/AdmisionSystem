package com.techstac.admission.repository;

import com.techstac.admission.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    // Get only pending students
    List<Student> findByStatus(String status);

    Optional<Student> findByEmail(String email);

    Student findByEmailAndPassword(String email, String password);

    List<Student> findByPaymentStatus(String paymentStatus);

    long countByStatus(String status);

    long countByFeesPaid(boolean feesPaid);

    List<Student> findByStatusOrderByIdAsc(String status);




}

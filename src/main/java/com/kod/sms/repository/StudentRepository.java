package com.kod.sms.repository;

import com.kod.sms.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    Page<Student> findByBranchAndYop(String branch, Integer yop, Pageable pageable);

    Page<Student> findByBranch(String branch, Pageable pageable);

    Page<Student> findByYop(Integer yop, Pageable pageable);
}

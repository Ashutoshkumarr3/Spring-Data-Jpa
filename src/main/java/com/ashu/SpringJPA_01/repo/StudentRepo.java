package com.ashu.SpringJPA_01.repo;

import com.ashu.SpringJPA_01.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository
public interface StudentRepo extends JpaRepository<Student,Integer> {

}

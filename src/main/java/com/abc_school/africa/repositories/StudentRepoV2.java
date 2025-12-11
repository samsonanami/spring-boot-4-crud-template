package com.abc_school.africa.repositories;

import com.abc_school.africa.models.entities.Student;
import com.abc_school.africa.models.entities.StudentV2;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepoV2 extends JpaRepository<StudentV2, Long> {

}

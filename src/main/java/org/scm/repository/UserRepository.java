package org.scm.repository;


import org.scm.entity.Scm;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface UserRepository extends JpaRepository<Scm, Long> {
    List<Scm> findByName(String name);
    List<Scm> findBySalary(Double salary);



}

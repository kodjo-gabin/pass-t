package com.passt.pass_t.repository;

import com.passt.pass_t.model.Depart;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartRepository extends JpaRepository<Depart, Long> {
}
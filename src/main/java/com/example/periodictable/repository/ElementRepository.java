package com.example.periodictable.repository;

import com.example.periodictable.model.Element;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ElementRepository extends JpaRepository<Element, Integer> {
    List<Element> findByGroupNumber(int groupNumber);
}
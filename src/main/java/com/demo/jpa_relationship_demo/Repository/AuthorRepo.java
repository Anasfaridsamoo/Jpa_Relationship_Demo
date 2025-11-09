package com.demo.jpa_relationship_demo.Repository;

import com.demo.jpa_relationship_demo.Entities.Author;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AuthorRepo extends JpaRepository<Author,Integer> {
}

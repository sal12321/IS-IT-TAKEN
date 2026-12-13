package com.BloomSearch.Search.repository;

import com.BloomSearch.Search.entity.RegisteredName;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


@Repository

public interface RegisteredNameRepo extends JpaRepository<RegisteredName, String> {


     boolean existsByUsername(String name);

}

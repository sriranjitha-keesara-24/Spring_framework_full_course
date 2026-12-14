package com.httpheaders;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface HeaderRepository extends CrudRepository<Orders, Integer> {

}

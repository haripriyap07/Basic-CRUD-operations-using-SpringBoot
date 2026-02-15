package com.example.mypro.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.example.mypro.model.Student;
import org.springframework.stereotype.Repository;

public interface StudentRepository extends MongoRepository<Student, String> {

}

package com.example.day6_api.repository;
import com.example.day6_api.model.userModel;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface userRepository extends MongoRepository<userModel, String> {

}

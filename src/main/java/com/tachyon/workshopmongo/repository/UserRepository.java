package com.tachyon.workshopmongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import com.tachyon.workshopmongo.domain.User;

public interface UserRepository extends MongoRepository<User, String> {

}

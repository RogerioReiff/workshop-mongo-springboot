package com.tachyon.workshopmongo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;

import com.tachyon.workshopmongo.domain.Post;

public interface PostRepository extends MongoRepository<Post, String> {

}

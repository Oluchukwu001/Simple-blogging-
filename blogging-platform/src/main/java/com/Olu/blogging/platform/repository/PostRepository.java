package com.Olu.blogging.platform.repository;

import com.Olu.blogging.platform.model.Comment;
import com.Olu.blogging.platform.model.Post;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PostRepository extends JpaRepository<Post,Integer> {

}

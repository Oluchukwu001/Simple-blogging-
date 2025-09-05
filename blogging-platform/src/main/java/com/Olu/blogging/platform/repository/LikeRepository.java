package com.Olu.blogging.platform.repository;

import com.Olu.blogging.platform.model.Comment;
import com.Olu.blogging.platform.model.Like;
import com.Olu.blogging.platform.model.Post;
import com.Olu.blogging.platform.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LikeRepository extends JpaRepository<Like,Integer> {
    boolean existsByUserAndPost(User user, Post post);
    void deleteByUserAndPost(User user, Post post);
    boolean existsByUserAndComment(User user, Comment comment);
    void deleteByUserAndComment(User user,Comment comment);
}

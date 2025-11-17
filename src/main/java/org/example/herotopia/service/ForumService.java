package org.example.herotopia.service;

import org.example.herotopia.entity.Forum;
import org.example.herotopia.entity.User;

import java.util.List;

public interface ForumService {

     Forum createForum(Forum forum) ;
     List<Forum> getAllForums() ;

     Forum getForumById(Long id);

     Forum updateForum(Long id, Forum forum);

     void deleteForum(Long id) ;


     Forum addUserToForum(Long forumId, Long userId) ;

     Forum removeUserFromForum(Long forumId, Long userId);
}

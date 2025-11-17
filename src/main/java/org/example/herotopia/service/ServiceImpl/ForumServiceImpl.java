package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Forum;
import org.example.herotopia.entity.User;
import org.example.herotopia.repository.ForumRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.ForumService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class ForumServiceImpl implements ForumService {
    @Autowired
    private ForumRepository forumRepository;
    @Autowired
    private UserRepository userRepository;

    public Forum createForum(Forum forum) {
        return forumRepository.save(forum);
    }

    public List<Forum> getAllForums() {
        return forumRepository.findAll();
    }

    public Forum getForumById(Long id) {
        return forumRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Forum not found"));
    }

    public Forum updateForum(Long id, Forum forum) {
        Forum existing = getForumById(id);

        existing.setTitle(forum.getTitle());
        existing.setDescription(forum.getDescription());

        return forumRepository.save(existing);
    }

    public void deleteForum(Long id) {
        forumRepository.deleteById(id);
    }



    public Forum addUserToForum(Long forumId, Long userId) {
        Forum forum = getForumById(forumId);
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        forum.getUsers().add(user);
        return forumRepository.save(forum);
    }

    public Forum removeUserFromForum(Long forumId, Long userId) {
        Forum forum = getForumById(forumId);
        forum.getUsers().removeIf(u -> u.getUserId().equals(userId));
        return forumRepository.save(forum);
    }
}

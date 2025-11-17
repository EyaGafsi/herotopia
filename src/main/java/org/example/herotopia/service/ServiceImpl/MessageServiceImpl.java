package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Forum;
import org.example.herotopia.entity.Message;
import org.example.herotopia.entity.User;
import org.example.herotopia.repository.ForumRepository;
import org.example.herotopia.repository.MessageRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;

@Service

public class MessageServiceImpl implements MessageService {
    @Autowired
    private MessageRepository messageRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ForumRepository forumRepository;

    public Message createMessage(Long userId, Long forumId, Message message) {

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Forum forum = forumRepository.findById(forumId)
                .orElseThrow(() -> new RuntimeException("Forum not found"));

        message.setUser(user);
        message.setForum(forum);
        message.setSentDate(new Date());

        return messageRepository.save(message);
    }

    public List<Message> getMessagesByForum(Long forumId) {
        Forum forum = forumRepository.findById(forumId)
                .orElseThrow(() -> new RuntimeException("Forum not found"));

        return forum.getMessages();
    }

    public Message getMessageById(Long id) {
        return messageRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Message not found"));
    }

    public Message updateMessage(Long id, Message updated) {
        Message existing = getMessageById(id);
        existing.setContent(updated.getContent());
        return messageRepository.save(existing);
    }

    public void deleteMessage(Long id) {
        messageRepository.deleteById(id);
    }
}

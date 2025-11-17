package org.example.herotopia.service;

import org.example.herotopia.entity.Forum;
import org.example.herotopia.entity.Message;
import org.example.herotopia.entity.User;

import java.util.Date;
import java.util.List;

public interface MessageService {

    Message createMessage(Long userId, Long forumId, Message message);

    List<Message> getMessagesByForum(Long forumId);

    Message getMessageById(Long id);

    Message updateMessage(Long id, Message updated);

    void deleteMessage(Long id);
}
package site.studybuddy.web.service;

import site.studybuddy.web.model.Message;
import java.util.List;

public interface MessageService {
    Message sendMessage(Long senderId, Long recipientId, String content);
    List<Message> getConversation(Long user1Id, Long user2Id);
    List<Message> getInbox(Long userId);
}
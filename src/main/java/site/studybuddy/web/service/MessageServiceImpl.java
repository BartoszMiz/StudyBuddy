package site.studybuddy.web.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import site.studybuddy.web.model.Message;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.repository.MessageRepository;
import site.studybuddy.web.repository.StudentRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MessageServiceImpl implements MessageService {

    private final MessageRepository messageRepository;
    private final StudentRepository studentRepository;

    @Override
    public Message sendMessage(Long senderId, Long recipientId, String content) {
        Student sender = studentRepository.findById(senderId)
                .orElseThrow(() -> new RuntimeException("Sender not found"));
        Student recipient = studentRepository.findById(recipientId)
                .orElseThrow(() -> new RuntimeException("Recipient not found"));

        Message msg = Message.builder()
                .sender(sender)
                .recipient(recipient)
                .content(content)
                .sentAt(LocalDateTime.now())
                .build();

        return messageRepository.save(msg);
    }

    @Override
    public List<Message> getConversation(Long user1Id, Long user2Id) {
        return messageRepository.findConversation(user1Id, user2Id);
    }

    @Override
    public List<Message> getInbox(Long userId) {
        return messageRepository.findByRecipientIdOrderBySentAtDesc(userId);
    }
}
package site.studybuddy.web.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import site.studybuddy.web.model.Message;
import java.util.List;

public interface MessageRepository extends JpaRepository<Message, Long> {

    @Query("SELECT m FROM Message m WHERE (m.sender.id = :user1 AND m.recipient.id = :user2) " +
            "OR (m.sender.id = :user2 AND m.recipient.id = :user1) ORDER BY m.sentAt ASC")
    List<Message> findConversation(Long user1, Long user2);
    List<Message> findByRecipientIdOrderBySentAtDesc(Long recipientId);
}
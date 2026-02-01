package site.studybuddy.web.controllers;
 
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import site.studybuddy.web.model.Message;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.service.MessageService;
import site.studybuddy.web.service.StudentService;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class PrivateMessageController {

    private final MessageService messageService;
    private final StudentService studentService;

    public PrivateMessageController(MessageService messageService, StudentService studentService) {
        this.messageService = messageService;
        this.studentService = studentService;
    }


    public static class SendMessageRequest {
        public Long receiverId;
        public String content;
    }


    @PostMapping
    public ResponseEntity<?> sendMessage(@RequestBody SendMessageRequest req, Authentication auth) {
        if (req == null || req.receiverId == null || req.content == null || req.content.trim().isEmpty()) {
            return ResponseEntity.badRequest().body("receiverId and content are required");
        }


        String senderLogin = auth.getName(); // zwykle email/username
        Student sender = studentService.findByLoginOrEmail(senderLogin)
                .orElseThrow(() -> new RuntimeException("Sender not found"));

        Student receiver = studentService.findById(req.receiverId)
                .orElseThrow(() -> new RuntimeException("Receiver not found"));

        if (sender.getId().equals(receiver.getId())) {
            return ResponseEntity.badRequest().body("You cannot send a message to yourself");
        }

        Message msg = new Message();
        msg.setSender(sender);
        msg.setReceiver(receiver);
        msg.setContent(req.content.trim());
        msg.setSentAt(LocalDateTime.now());
        msg.setRead(false);

        Message saved = messageService.save(msg);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }


    @GetMapping("/thread/{otherStudentId}")
    public ResponseEntity<?> getThread(@PathVariable Long otherStudentId, Authentication auth) {
        String meLogin = auth.getName();
        Student me = studentService.findByLoginOrEmail(meLogin)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Student other = studentService.findById(otherStudentId)
                .orElseThrow(() -> new RuntimeException("Other student not found"));

        List<Message> thread = messageService.getThread(me.getId(), other.getId());
        return ResponseEntity.ok(thread);
    }


    @GetMapping("/conversations")
    public ResponseEntity<?> getConversations(Authentication auth) {
        String meLogin = auth.getName();
        Student me = studentService.findByLoginOrEmail(meLogin)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return ResponseEntity.ok(messageService.getConversations(me.getId()));
    }


    @PostMapping("/{messageId}/read")
    public ResponseEntity<?> markAsRead(@PathVariable Long messageId, Authentication auth) {
        String meLogin = auth.getName();
        Student me = studentService.findByLoginOrEmail(meLogin)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        Message msg = messageService.findById(messageId)
                .orElseThrow(() -> new RuntimeException("Message not found"));


        if (msg.getReceiver() == null || !me.getId().equals(msg.getReceiver().getId())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body("Not allowed");
        }

        msg.setRead(true);
        messageService.save(msg);

        return ResponseEntity.ok("OK");
    }


    @GetMapping("/unread/count")
    public ResponseEntity<?> unreadCount(Authentication auth) {
        String meLogin = auth.getName();
        Student me = studentService.findByLoginOrEmail(meLogin)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        long count = messageService.countUnread(me.getId());
        return ResponseEntity.ok(count);
    }
}

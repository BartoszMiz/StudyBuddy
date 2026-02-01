package site.studybuddy.web.controllers;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import site.studybuddy.web.model.Message;
import site.studybuddy.web.model.Student;
import site.studybuddy.web.service.MessageService;
import site.studybuddy.web.service.StudentService;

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
        public Long recipientId;
        public String content;
    }

    @PostMapping
    public ResponseEntity<Message> send(@RequestBody SendMessageRequest req,
                                        Authentication authentication) {
        if (req == null || req.recipientId == null || req.content == null || req.content.isBlank()) {
            return ResponseEntity.badRequest().build();
        }

        Student me = getCurrentStudent(authentication);
        Long meId = toLongId(me.getId());

        Message sent = messageService.sendMessage(meId, req.recipientId, req.content);
        return ResponseEntity.ok(sent);
    }

    @GetMapping("/conversation/{otherUserId}")
    public ResponseEntity<List<Message>> conversation(@PathVariable Long otherUserId,
                                                      Authentication authentication) {
        Student me = getCurrentStudent(authentication);
        Long meId = toLongId(me.getId());

        return ResponseEntity.ok(messageService.getConversation(meId, otherUserId));
    }

    @GetMapping("/inbox")
    public ResponseEntity<List<Message>> inbox(Authentication authentication) {
        Student me = getCurrentStudent(authentication);
        Long meId = toLongId(me.getId());

        return ResponseEntity.ok(messageService.getInbox(meId));
    }

    private Student getCurrentStudent(Authentication authentication) {
        if (authentication == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }

        return studentService.findByEmail(authentication.getName())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED));
    }

    private Long toLongId(Integer id) {
        if (id == null) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED);
        }
        return id.longValue();
    }
}

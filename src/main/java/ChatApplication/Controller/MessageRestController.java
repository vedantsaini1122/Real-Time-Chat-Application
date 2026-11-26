package ChatApplication.Controller;

import ChatApplication.Entity.message;
import ChatApplication.Service.MessageService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/messages")
public class MessageRestController {

    private final MessageService messageService;

    public MessageRestController(MessageService messageService) {
        this.messageService = messageService;
    }

    @PostMapping
    public message saveMessage(@RequestBody message msg) {
        return messageService.saveMessage(msg);
    }
    @GetMapping
    public List<message> getAllMessages() {
        return messageService.getAllMessages();
    }

    @GetMapping("/room/{roomId}")
    public List<message> getMessagesByRoomId(@PathVariable String roomId) {
        return messageService.getMessagesByRoomId(roomId);
    }
}
package ChatApplication.Controller;

import ChatApplication.Service.MessageService;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class ChatController {

    private final MessageService messageService;

    public ChatController(MessageService messageService){
        this.messageService = messageService;
    }

    @MessageMapping("/Chat.send")
    @SendTo("/topic/general")
    public String sendMessage(String message) {
        return message;
    }
}

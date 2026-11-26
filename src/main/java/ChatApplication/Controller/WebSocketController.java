
package ChatApplication.Controller;

import ChatApplication.Entity.message;
import ChatApplication.Service.MessageService;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class WebSocketController {

    private final MessageService messageService;
    private final SimpMessagingTemplate messagingTemplate;

    public WebSocketController(
            MessageService messageService,
            SimpMessagingTemplate messagingTemplate) {

        this.messageService = messageService;
        this.messagingTemplate = messagingTemplate;
    }

    @MessageMapping("/chat.sendMessage")
    public void sendMessage(@Payload message msg) {

        message savedMessage = messageService.saveMessage(msg);

        messagingTemplate.convertAndSend(
                "/topic/" + savedMessage.getRoomId(),
                savedMessage
        );
    }
}

package ChatApplication.Service;

import ChatApplication.Entity.message;
import ChatApplication.Reposistory.MessageReposistory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageService {

    private final MessageReposistory messageReposistory;

    public MessageService(MessageReposistory messageReposistory) {
        this.messageReposistory = messageReposistory;
    }

    public message saveMessage(message msg) {
        return messageReposistory.save(msg);
    }

    // Get all messages
    public List<message> getAllMessages() {
        return messageReposistory.findAll();
    }

    // Get messages for a specific room
    public List<message> getMessagesByRoomId(String roomId) {
        return messageReposistory.findByRoomId(roomId);
    }
}
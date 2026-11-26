package ChatApplication;

import ChatApplication.Entity.message;
import ChatApplication.Reposistory.MessageReposistory;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.Instant;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
class ChatApplicationTests {

	@Autowired
	private MessageReposistory messageRepository;

	@Test
	void contextLoads() {
	}

	@Test
	void testSaveMessage() {
		message msg = new message();
		msg.setSender("Vedant");
		msg.setContent("Connection is Sucessfull");
		msg.setTimestamp(Instant.now());
		msg.setRoomId("general");

		message savedMessage = messageRepository.save(msg);

		assertNotNull(savedMessage.getId());
	}
}
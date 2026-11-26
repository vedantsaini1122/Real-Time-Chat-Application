package ChatApplication.Reposistory;

import java.util.List;
import ChatApplication.Entity.message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageReposistory extends JpaRepository<message, Long> {

    List<message> findByRoomId(String roomId);

}
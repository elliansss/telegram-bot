package pro.sky.telegrambot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pro.sky.telegrambot.model.NotificationTask;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificationTaskRepository extends JpaRepository<NotificationTask, Long> {

    List<NotificationTask> findByNotificationDateTimeLessThanEqualAndStatus(
            LocalDateTime currentTime, String status);

    List<NotificationTask> findByNotificationDateTimeAndStatus(
            LocalDateTime dateTime, String status);

    List<NotificationTask> findByChatId(Long chatId);

    List<NotificationTask> findByStatus(String status);
}
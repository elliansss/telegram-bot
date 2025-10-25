package pro.sky.telegrambot;

import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class NotificationService {

    private final NotificationTaskRepository repository;

    public NotificationService(NotificationTaskRepository repository) {
        this.repository = repository;
    }

    public boolean saveNotification(String message, Long chatId) {
        try {
            String[] parts = message.split(" ", 3);
            if (parts.length < 3) return false;

            String date = parts[0];
            String time = parts[1];
            String text = parts[2];

            String dateTimeString = date + " " + time;
            LocalDateTime notificationTime = LocalDateTime.parse(dateTimeString,
                    DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm"));

            if (notificationTime.isBefore(LocalDateTime.now())) return false;

            NotificationTask task = new NotificationTask(chatId, text, notificationTime);
            repository.save(task);
            return true;

        } catch (Exception e) {
            return false;
        }
    }
}
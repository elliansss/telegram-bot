package pro.sky.telegrambot.service;

import com.pengrad.telegrambot.TelegramBot;
import com.pengrad.telegrambot.request.SendMessage;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import pro.sky.telegrambot.model.NotificationTask;
import pro.sky.telegrambot.repository.NotificationTaskRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationSchedulerService {

    private final NotificationTaskRepository repository;
    private final TelegramBot telegramBot;

    public NotificationSchedulerService(NotificationTaskRepository repository, TelegramBot telegramBot) {
        this.repository = repository;
        this.telegramBot = telegramBot;
    }

    @Scheduled(cron = "0 * * * * *")
    public void sendNotifications() {
        LocalDateTime now = LocalDateTime.now().withSecond(0).withNano(0);

        List<NotificationTask> tasks = repository.findByNotificationDateTimeAndStatus(now, "SCHEDULED");

        for (NotificationTask task : tasks) {
            String message = "Напоминание: " + task.getNotificationText();
            SendMessage telegramMessage = new SendMessage(task.getChatId(), message);
            telegramBot.execute(telegramMessage);

            task.setStatus("SENT");
            repository.save(task);
        }
    }
}
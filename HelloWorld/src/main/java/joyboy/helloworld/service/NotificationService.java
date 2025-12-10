package joyboy.helloworld.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class NotificationService {
    private MessageService messageService;

    @Autowired
    public NotificationService(MessageService messageService) {
        this.messageService = messageService;
        System.out.println("Notification: " + messageService.getMessage());
    }

    public MessageService getMessageService() {
        return messageService;
    }

    public String notifier(){
        return "notification de prod" + messageService.getMessage();
    }

}
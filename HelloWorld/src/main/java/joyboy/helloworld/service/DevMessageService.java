package joyboy.helloworld.service;

import joyboy.helloworld.service.MessageService;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("dev")
public class DevMessageService implements MessageService {
    @Override
    public String getMessage() {
        return "Message envoyé par le Service de DÉVELOPPEMENT.";
    }
}
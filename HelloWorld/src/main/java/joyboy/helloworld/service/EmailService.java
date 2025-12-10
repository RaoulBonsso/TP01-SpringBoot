package joyboy.helloworld.service;

import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Primary
@Profile("default")
public class EmailService implements MessageService {
    @Override
    public String getMessage() {
        return "Message envoyé par email.";
    }
}
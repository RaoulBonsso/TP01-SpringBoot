package joyboy.helloworld.service;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("sms")
public class SmsService implements MessageService {
    @Override
    public String getMessage() {
        return "Message envoyé par SMS.";
    }
}
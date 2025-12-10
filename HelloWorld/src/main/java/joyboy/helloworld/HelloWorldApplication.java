package joyboy.helloworld;

import joyboy.helloworld.service.BavardService;
import joyboy.helloworld.service.NotificationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class HelloWorldApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(HelloWorldApplication.class, args);
    }

    private BavardService bavardService;
    private  NotificationService notificationService;

    @Autowired
    public HelloWorldApplication(BavardService bavardService, NotificationService notificationService) {
        this.bavardService = bavardService;
        this.notificationService = notificationService;
    }

    @GetMapping("hello")
    public String Hello(){
        bavardService.Parler();
        return "Welcome to Joyboy!";

    }
    @GetMapping("message")
    public String voila(){
        return notificationService.getMessageService().getMessage();
    }
@GetMapping("blabla")
    public String blala(){
    return bavardService.Parler();
    }
    @Override
    public void run(String... args) throws Exception{
        System.out.println(notificationService.notifier());
    }


}

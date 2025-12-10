package joyboy.helloworld.service;

import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class BavardService {
    @Value("${spring.application.name}: default value")
    private String nom;

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String Parler(){
        String nom = this.nom;
        System.out.println("nom : " + this.getClass().getSimpleName()+ this.getNom());
        return nom;
    }

    @PostConstruct
    private void postConstruct(){
        System.out.println("postConstruct du nom  : " + this.getClass().getSimpleName());
    }


}

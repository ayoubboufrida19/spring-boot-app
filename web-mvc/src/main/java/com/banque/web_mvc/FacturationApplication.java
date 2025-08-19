package com.banque.web_mvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Main application class .
 * This is a Spring Boot application that manages clients, invoices, and invoice lines.
 */
@SpringBootApplication
public class FacturationApplication {

   
     
    public static void main(String[] args) {
        SpringApplication.run(FacturationApplication.class, args);
        System.out.println(" Application de facturation démarrée avec succès !");
    }
}

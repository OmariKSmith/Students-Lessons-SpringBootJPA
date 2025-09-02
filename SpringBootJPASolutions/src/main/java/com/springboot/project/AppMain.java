package com.springboot.project;

import com.springboot.project._01_model.Account;
import com.springboot.project._01_model.Message;
import com.springboot.project._02_repository.AccountRepository;
import com.springboot.project._02_repository.MessageRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDateTime;

@SpringBootApplication
public class AppMain {
    public static void main(String[] args) {
        SpringApplication.run(AppMain.class, args);
    }

        @Bean
         CommandLineRunner run(AccountRepository accountRepo, MessageRepository messageRepo) {
            return args -> {
                System.out.println(" MessengerApp CommandLineRunner started...");

                // Create Account
                Account acc = new Account(null, "omari_dev", "securePass");
                acc = accountRepo.save(acc);
                System.out.println(" Created Account: " + acc);

                //  Read Account
                Account found = accountRepo.findById(acc.getId()).orElseThrow();
                System.out.println(" Fetched Account: " + found);

                //  Update Account
                found.setPassword("newSecurePass");
                Account updated = accountRepo.save(found);
                System.out.println(" Updated Account: " + updated);

                //  Create Message
                Message msg = new Message();
                msg.setPostedBy(updated);
                msg.setMessageText("Hello from Omari!");
                msg.setTimePostedEpoch(LocalDateTime.now());
                msg = messageRepo.save(msg);
                System.out.println(" Sent Message: " + msg);

                //  Read Message
                Message fetchedMsg = messageRepo.findById(msg.getMessageId()).orElseThrow();
                System.out.println(" Fetched Message: " + fetchedMsg);

                //  Delete Message
                messageRepo.delete(fetchedMsg);
                System.out.println(" Deleted Message ID: " + fetchedMsg.getMessageId());

                //  Delete Account
                accountRepo.deleteById(updated.getId());
                System.out.println(" Deleted Account ID: " + updated.getId());

                System.out.println(" MessengerApp CRUD test completed.");
            };
        }

}

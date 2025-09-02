package com.springboot.project._02_repository;

import com.springboot.project._01_model.Account;
import com.springboot.project._01_model.Message;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.TestPropertySource;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@TestPropertySource(locations = "classpath:application.properties")
@Transactional(propagation = Propagation.NOT_SUPPORTED)
class MessageRepositoryTest {

    @Autowired
    private MessageRepository messageRepository;

    @Autowired
    private AccountRepository accountRepository;

    private Account sender;
    private Message testMessage;

    @BeforeEach
    void setUp() {
        sender = new Account(null, "omari_dev", "securePass");
        sender = accountRepository.save(sender);

        testMessage = new Message();
        testMessage.setPostedBy(sender);
        testMessage.setMessageText("Test message content");
        testMessage.setTimePostedEpoch(LocalDateTime.now());
    }

    @Test
    void testCreateMessage() {
        Message saved = messageRepository.save(testMessage);
        assertThat(saved.getMessageId()).isNotNull();
        assertThat(saved.getMessageText()).isEqualTo("Test message content");
    }

    @Test
    void testReadMessage() {
        Message saved = messageRepository.save(testMessage);
        Optional<Message> found = messageRepository.findById(saved.getMessageId());

        assertThat(found).isPresent();
        assertThat(found.get().getMessageText()).isEqualTo("Test message content");
    }

    @Test
    void testUpdateMessage() {
        Message saved = messageRepository.save(testMessage);
        saved.setMessageText("Updated content");
        Message updated = messageRepository.save(saved);

        assertThat(updated.getMessageText()).isEqualTo("Updated content");
    }

    @Test
    void testDeleteMessage() {
        Message saved = messageRepository.save(testMessage);
        messageRepository.delete(saved);

        Optional<Message> deleted = messageRepository.findById(saved.getMessageId());
        assertThat(deleted).isNotPresent();
    }

    @Test
    void testFindAllMessages() {
        messageRepository.save(testMessage);
        List<Message> messages = messageRepository.findAll();

        assertThat(messages).isNotEmpty();
        assertThat(messages.get(0).getPostedBy().getUsername()).isEqualTo("omari_dev");
    }
}

package com.springboot.project._02_repository;

import com.springboot.project._01_model.Message;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MessageRepository extends JpaRepository<Message, Long> {
}

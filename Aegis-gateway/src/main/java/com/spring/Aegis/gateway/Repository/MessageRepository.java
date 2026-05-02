package com.spring.Aegis.gateway.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.spring.Aegis.gateway.Entity.Message;

public interface MessageRepository extends JpaRepository<Message, Long> {
    List<Message> findByReceiver(String receiver);


}

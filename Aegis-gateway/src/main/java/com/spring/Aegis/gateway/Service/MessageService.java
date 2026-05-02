package com.spring.Aegis.gateway.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.spring.Aegis.gateway.Entity.Message;
import com.spring.Aegis.gateway.Repository.MessageRepository;

@Service
public class MessageService {

    @Autowired
    private MessageRepository repo;

    @Autowired
    private EncryptionService encryptionService;

    public Message sendMessage(Message msg) {

        String encrypted = encryptionService.encrypt(msg.getContent());
        msg.setEncryptedContent(encrypted);

        return repo.save(msg);
    }

    public List<Message> getMessages(String receiver) {
        List<Message> messages = repo.findByReceiver(receiver);

        // decrypt before sending
        for (Message m : messages) {
            String decrypted = encryptionService.decrypt(m.getEncryptedContent());
            m.setContent(decrypted);
        }

        return messages;
    }
}

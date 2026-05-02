package com.spring.Aegis.gateway.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.Aegis.gateway.Entity.Message;
import com.spring.Aegis.gateway.Service.MessageService;

@CrossOrigin("*")
@RestController
@RequestMapping("/messages")
public class MessageController {

    @Autowired
    private MessageService service;

    @PostMapping("/send")
    public Message send(@RequestBody Message msg) {
        return service.sendMessage(msg);
    }

    @GetMapping("/receive/{username}")
    public List<Message> receive(@PathVariable String username) {
        return service.getMessages(username);
    }
}

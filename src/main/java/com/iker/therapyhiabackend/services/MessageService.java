package com.iker.therapyhiabackend.services;

import com.iker.therapyhiabackend.dtos.messageDtos.SaveMessageRequest;
import com.iker.therapyhiabackend.entities.Message;
import com.iker.therapyhiabackend.repositories.MessageRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class MessageService {
    private final MessageRepository repository;

    public MessageService(MessageRepository repository) {
        this.repository = repository;
    }

    public void saveMessage(SaveMessageRequest request) {
        Message message = new Message();
        message.setMessage(request.getMessage());
        repository.save(message);
    }

    @Transactional
    public void deleteMessage(Long id) {
        Optional<Message> opMessage = repository.findById(id);
        opMessage.ifPresentOrElse(
                m -> repository.delete(m),
                () -> System.out.println("Error deleting message!")
        );
    }
}

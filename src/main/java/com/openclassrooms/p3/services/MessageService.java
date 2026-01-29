package com.openclassrooms.p3.services;

import com.openclassrooms.p3.dtos.MessageRequestDto;
import com.openclassrooms.p3.entities.Message;
import com.openclassrooms.p3.repositories.MessageRepository;
import java.time.LocalDateTime;
import java.util.Optional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class MessageService {

    private MessageRepository messageRepository;

    public Optional<Message> getMessage(final Long id) {
        return messageRepository.findById(id);
    }

    public Iterable<Message> getMessages() {
        return messageRepository.findAll();
    }

    public void deleteMessage(final Long id) {
        messageRepository.deleteById(id);
    }

    public Message saveMessage(Long userId, MessageRequestDto message) {
        LocalDateTime currentTime = LocalDateTime.now();

        Message newMessage = new Message();
        newMessage.setUserId(userId);
        newMessage.setRentalId(message.rental_id());
        newMessage.setMessage(message.message());
        newMessage.setCreatedAt(currentTime);
        newMessage.setUpdatedAt(currentTime);

        return messageRepository.save(newMessage);
    }
}

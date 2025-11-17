package org.example.herotopia.service.ServiceImpl;

import org.example.herotopia.entity.Event;
import org.example.herotopia.repository.EventRepository;
import org.example.herotopia.repository.UserRepository;
import org.example.herotopia.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventServiceImpl implements EventService {
@Autowired
    private  EventRepository eventRepository;
    @Autowired
private  UserRepository userRepository;


    public Event createEvent(Event event, Long creatorId) {
        event.setCreator(
                userRepository.findById(creatorId)
                        .orElseThrow(() -> new RuntimeException("User not found with id: " + creatorId))
        );
        return eventRepository.save(event);
    }

    public List<Event> getAllEvents() {
        return eventRepository.findAll();
    }

    public Event getEventById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Event not found with id: " + id));
    }

    public Event updateEvent(Long id, Event newEvent) {
        Event existing = getEventById(id);

        existing.setTitle(newEvent.getTitle());
        existing.setDate(newEvent.getDate());
        existing.setLocation(newEvent.getLocation());
        existing.setDescription(newEvent.getDescription());

        return eventRepository.save(existing);
    }

    public void deleteEvent(Long id) {
        eventRepository.deleteById(id);
    }
}
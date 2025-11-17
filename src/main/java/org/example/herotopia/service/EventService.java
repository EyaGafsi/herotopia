package org.example.herotopia.service;

import org.example.herotopia.entity.Event;

import java.util.List;

public interface EventService {


     Event createEvent(Event event, Long creatorId);
     List<Event> getAllEvents();
     Event getEventById(Long id);
     Event updateEvent(Long id, Event newEvent) ;

     void deleteEvent(Long id) ;
}

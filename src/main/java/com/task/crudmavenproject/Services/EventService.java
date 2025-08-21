package com.task.crudmavenproject.Services;

import com.task.crudmavenproject.Entity.Event;
import com.task.crudmavenproject.Repositories.EventRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EventService {
    private final EventRepository repo;
    public EventService(EventRepository repo) { this.repo = repo; }

    public void log(String action, String details, Long employeeId) {
        Event e = Event.builder()
                .action(action)
                .details(details)
                .employeeId(employeeId)
                .timestamp(LocalDateTime.now())
                .build();
        repo.save(e);
    }
    public Event createEvent(Event event) {
        return repo.save(event);
    }
    public List<Event> getAllEvents() {
        return repo.findAll();
    }
}

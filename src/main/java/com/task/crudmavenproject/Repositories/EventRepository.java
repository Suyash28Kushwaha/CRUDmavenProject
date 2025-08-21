package com.task.crudmavenproject.Repositories;

import com.task.crudmavenproject.Entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {}
package com.example.queue_backend;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*")
@RequestMapping("/api")
public class QueueController {

    private final QueueRepository repo;

    public QueueController(QueueRepository repo) {
        this.repo = repo;
    }

    @PostMapping("/add")
    public Queue add(@RequestBody Queue q) {
        return repo.save(q);
    }

    @GetMapping("/queue")
    public List<Queue> getQueue() {
        return repo.findAll();
    }

    @DeleteMapping("/next")
    public String next() {
        List<Queue> list = repo.findAll();
        if (!list.isEmpty()) {
            repo.deleteById(list.get(0).getId());
        }
        return "Next called";
    }
}
package com.tasks.service;

import com.tasks.dto.TaskEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class TaskProducer {

    private KafkaTemplate<String, TaskEvent> kafkaTemplate;

    public TaskProducer(KafkaTemplate kafkaTemplate){

        this.kafkaTemplate=kafkaTemplate;
    }

    public void sendTaskCreated(TaskEvent taskEvent) {

        kafkaTemplate.send("task-topic", taskEvent);
    }
}

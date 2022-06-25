package io.toys.catalog.kafka

import org.springframework.kafka.annotation.KafkaListener
import org.springframework.stereotype.Service


//@Service
//class KafkaTopicListeners {
//    @KafkaListener(topics = ["topic"], groupId = "\${spring.kafka.consumer.group-id}")
//    fun listenFederation(message: Map<String, Any>) {
//        println("Received Message in group foo: $message")
//    }
//}
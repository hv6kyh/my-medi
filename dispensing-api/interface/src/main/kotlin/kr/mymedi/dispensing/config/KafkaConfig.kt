package kr.mymedi.dispensing.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
class KafkaConfig {
    companion object {
        const val DISPENSING_EVENTS_TOPIC = "dispensing-events"
        const val PARTITION_COUNT = 3
    }

    @Bean
    fun dispensingEventsTopic(): NewTopic {
        return TopicBuilder.name(DISPENSING_EVENTS_TOPIC)
            .partitions(PARTITION_COUNT)
            .replicas(1)
            .build()
    }
}

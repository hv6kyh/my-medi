package kr.mymedi.consultation.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
class KafkaConfig {
    companion object {
        const val CONSULTATION_EVENTS_TOPIC = "consultation-events"
        const val PARTITION_COUNT = 3
    }

    @Bean
    fun consultationEventsTopic(): NewTopic {
        return TopicBuilder.name(CONSULTATION_EVENTS_TOPIC)
            .partitions(PARTITION_COUNT)
            .replicas(1)
            .build()
    }
}

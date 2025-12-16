package kr.mymedi.delivery.config

import org.apache.kafka.clients.admin.NewTopic
import org.springframework.context.annotation.Bean
import org.springframework.context.annotation.Configuration
import org.springframework.kafka.config.TopicBuilder

@Configuration
class KafkaConfig {
    companion object {
        const val DELIVERY_EVENTS_TOPIC = "delivery-events"
        const val PARTITION_COUNT = 3
    }

    @Bean
    fun deliveryEventsTopic(): NewTopic {
        return TopicBuilder.name(DELIVERY_EVENTS_TOPIC)
            .partitions(PARTITION_COUNT)
            .replicas(1)
            .build()
    }
}

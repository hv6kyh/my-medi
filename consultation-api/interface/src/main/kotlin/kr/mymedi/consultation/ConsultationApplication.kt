package kr.mymedi.consultation

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["kr.mymedi.consultation"])
class ConsultationApplication

fun main(args: Array<String>) {
    runApplication<ConsultationApplication>(*args)
}

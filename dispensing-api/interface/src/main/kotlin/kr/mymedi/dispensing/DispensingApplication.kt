package kr.mymedi.dispensing

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["kr.mymedi.dispensing"])
class DispensingApplication

fun main(args: Array<String>) {
    runApplication<DispensingApplication>(*args)
}

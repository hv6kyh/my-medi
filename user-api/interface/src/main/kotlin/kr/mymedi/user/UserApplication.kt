package kr.mymedi.user

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["kr.mymedi.user"])
class UserApplication

fun main(args: Array<String>) {
    runApplication<UserApplication>(*args)
}

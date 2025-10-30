package com.hjhello423.playground

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication(scanBasePackages = ["com.hjhello423.playground"])
class KotlinSpringPlaygroundApplication

fun main(args: Array<String>) {
    runApplication<KotlinSpringPlaygroundApplication>(*args)
}

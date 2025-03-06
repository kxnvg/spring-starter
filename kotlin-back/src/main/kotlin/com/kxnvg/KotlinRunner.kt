package com.kxnvg

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class KotlinRunner

fun main(args: Array<String>) {
    runApplication<KotlinRunner>(*args)
}

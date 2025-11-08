package com.bumblebee.words_of_wisdom_app

import org.springframework.boot.autoconfigure.SpringBootApplication
import org.springframework.boot.runApplication

@SpringBootApplication
class WordsOfWisdomAppApplication

fun main(args: Array<String>) {
	runApplication<WordsOfWisdomAppApplication>(*args)
}

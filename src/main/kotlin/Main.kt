package com.arsir.dev

fun main() {
    println(whatBobReplies("How are you?"))
    println(whatBobReplies("WHAT'S UP?"))
    println(whatBobReplies("I'M LEAVING."))
    println(whatBobReplies("     "))
    println(whatBobReplies("Hello there."))
}

private fun whatBobReplies(message: String): String {
    val trimmedMessage = message.trim()
    val isQuestion = trimmedMessage.endsWith("?")
    val isYelling = trimmedMessage.any { it.isLetter() } || trimmedMessage.all { !it.isLetter() || it.isUpperCase() }
    val isSilence = trimmedMessage.isEmpty()

    return when {
        isQuestion && isYelling -> "Calm down, I know what I'm doing!"
        isYelling -> "Whoa, chill out!"
        isQuestion -> "Sure."
        isSilence -> "Fine. Be that way!"
        else -> "Whatever."
    }
}
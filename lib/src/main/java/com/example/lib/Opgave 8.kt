fun filterWordsByLength(words: List<String>, minLength: Int): List<String> {
    return words.filter { it.length >= minLength }
}

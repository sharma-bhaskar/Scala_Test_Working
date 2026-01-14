package com.dollar.service

class StringProcessor {
  def countVowels(str: String): Int = {
    if (str.isEmpty) throw new RuntimeException("Empty String")
    var count = 0
    val vowels = "aeiouAEIOU"

    for (char <- str.toCharArray) {
      if (vowels.contains(char)) count += 1
    }
    count
  }

}

import com.dollar.service.StringProcessor
import org.scalatest.flatspec.AnyFlatSpec

class StringProcessorTest extends AnyFlatSpec{

  "vowel count" should "count of the vowel in string" in {
    val string = "aeiou"
    val count = 5
    val stringProcessorTest = new StringProcessor()
    val result = stringProcessorTest.countVowels(string)
    assert(result == count)
  }

  "non vowel string" should "count of the vowel in string" in {
    val string = "hhfhiebt"
    val stringProcessorTest = new StringProcessor()
    val result = stringProcessorTest.countVowels(string)
    assert(result > 0)
  }

}

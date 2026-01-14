import com.dollar.bank.Calculator
import org.scalatest.flatspec.AnyFlatSpec

class CalculatorSpec extends AnyFlatSpec{

  val calc = new Calculator()

  "Calculating two number" should "correct two values" in {

    val a = 10
    val b = 20
    val result = calc.sum(a,b)
    assert(result > 0)
  }

  "Both positive number" should "return positive numbers" in {
    val a = 10
    val b = 20
    val result = calc.sum(a,b)
    assert(result > 0)
  }

  "Both negative number" should "return negative numbers" in {
    val a = -10
    val b = -20
    val result = calc.sum(a,b)
    assert(result < 0)
  }

}

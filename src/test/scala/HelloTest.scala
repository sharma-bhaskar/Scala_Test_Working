import com.dollar.bank.Hello
import org.scalatest.flatspec.AnyFlatSpec

class HelloTest extends AnyFlatSpec{

  it should "Correct the display Solution" in  {
    assert(Hello.displaySolution == "Hello World")
  }


}

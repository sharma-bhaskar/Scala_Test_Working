import com.dollar.bank.{Binary, Conversion, Decimal}
import org.scalatest.flatspec.AnyFlatSpec

class DecimalBinarySpec extends AnyFlatSpec{

  "base conversion utility" should "convert a number 99 into a binary number 1100011" in {
    val binary: Binary = Conversion.decimalToBinary(Decimal("99"))
    assert(binary.number == "1100011")
  }


  }

import com.dollar.service.TranslateService
import org.scalatest.funsuite.AsyncFunSuite

import scala.concurrent.{ExecutionContext, Future}

class TranslateServiceTest extends AsyncFunSuite {

  test("pending and non-pending callbacks") {
    val translate = new TranslateService()
    val result: Future[String] = translate.call("hello")
    result map { result => assert(result == "world") }
  }

  test("call: if empty string is given throws EmptyStringException") {
    val translate = new TranslateService()
    val result: Future[String] = translate.call("")
    recoverToSucceededIf[RuntimeException] {
      result
    }
  }

}

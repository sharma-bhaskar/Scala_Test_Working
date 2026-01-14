import com.dollar.login.LoginManager
import org.scalatest.flatspec.AnyFlatSpec

import scala.collection.immutable.HashMap


class LoginManagerTest extends AnyFlatSpec{

  val userRepo: HashMap[String, String] =  HashMap(("myuser", "mypassword"))
  val loginManagerTest = new LoginManager(userRepo)

  "Credentials true" should "return true" in {
    val username = "myuser"
    val password = "mypassword"
    assert(loginManagerTest.login(username,password))
  }

  "password empty" should "return exception" in {
    val username = "myuser"
    val password = ""
    assertThrows[RuntimeException]{
      loginManagerTest.login(username,password)
    }
  }

  "password false" should "return exception" in {
    val username = "myuser"
    val password = "kxdxds"
    assertThrows[RuntimeException]{
      loginManagerTest.login(username,password)
    }
  }

}

package steps

import io.cucumber.scala.{EN, ScalaDsl}
import org.openqa.selenium.{By, WebElement}
import pages.{InventoryPage, LoginPage}
import utils.DriverManager


class SauceDemoSteps extends ScalaDsl with EN {

  val driver = DriverManager.driver
  val loginPage = new LoginPage(driver)
  val inventoryPage = new InventoryPage(driver)
  var selectedItem: WebElement = _

  Given("I navigate to the SauceDemo login page") {
    loginPage.navigate()
  }

  When("""I login with username "{word}" and password "{word}"""") {
    (username: String, password: String) =>
      loginPage.login(username, password)
  }

  When("I select the highest priced item") {
    selectedItem = inventoryPage.getHighestPricedItem
  }

  When("I add the highest priced item to the cart") {
    inventoryPage.addToCart(selectedItem)
    inventoryPage.goToCart()
  }

  Then("the item should be in the cart") {
    val cartItems = driver.findElements(By.className("cart_item"))
    assert(cartItems.size() == 1)
  }
}


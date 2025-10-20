package pages

import org.openqa.selenium.{By, WebDriver, WebElement}
import scala.jdk.CollectionConverters._

class InventoryPage(driver: WebDriver) {

  def getHighestPricedItem: WebElement = {
    val prices = driver.findElements(By.cssSelector("[data-test='inventory-item']")).asScala

    prices.maxBy { item =>
      val priceText = item.findElement(By.cssSelector("[data-test='inventory-item-price']")).getText.stripPrefix("$")
      priceText.toDouble
    }
  }

  def addToCart(item: WebElement): Unit = {
    item.findElement(By.tagName("button")).click()
  }

  def goToCart(): Unit = {
    driver.findElement(By.className("shopping_cart_link")).click()
  }
}

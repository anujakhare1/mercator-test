package pages

import org.openqa.selenium.By
import org.openqa.selenium.WebDriver

class LoginPage(driver: WebDriver) {
  def navigate(): Unit = driver.get("https://www.saucedemo.com/")

  def login(username: String, password: String): Unit = {
    driver.findElement(By.id("user-name")).sendKeys(username)
    driver.findElement(By.id("password")).sendKeys(password)
    driver.findElement(By.id("login-button")).click()
  }
}

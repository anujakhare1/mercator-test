package utils

import org.openqa.selenium.WebDriver
import org.openqa.selenium.chrome.ChromeDriver

object DriverManager {
  lazy val driver: WebDriver = new ChromeDriver()

  def quit(): Unit = {
    driver.quit()
  }
}

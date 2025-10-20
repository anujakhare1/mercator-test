package suites

import io.cucumber.junit.Cucumber
import io.cucumber.junit.CucumberOptions
import org.junit.AfterClass
import org.junit.runner.RunWith
import utils.DriverManager

@RunWith(classOf[Cucumber])
@CucumberOptions(
  features = Array("src/test/resources/features"),
  glue = Array("steps"),
  plugin = Array("pretty", "html:target/cucumber-report.html"),
  monochrome = true
)
class RunFeature {

}

object RunFeature {
  @AfterClass
  def tearDown(): Unit = {
    DriverManager.quit()
  }
}


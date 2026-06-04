package projects;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = "src/main/java/projects/easemytrip.feature",
        glue = "projects",
        monochrome = true,
        plugin = {
                "pretty",
                "html:target/cucumber-report.html"
        }
)
public class TestRunner {
}
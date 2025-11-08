package TestRunner;


import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

// Tells JUnit to run tests using Cucumber
@RunWith(Cucumber.class)

// Cucumber Configuration Options
@CucumberOptions(
    features = "src\\test\\resources\\feature",     // Path of your .feature files
    glue = {"Step_Definitions"},                   // Package name of Step Definitions (and Hooks if any)
    plugin = {                                    // Reporting plugins
        "pretty",                                 // Prints steps clearly in console
        "json:target/CucumberReports/JSONReport.json" // Generates JSON report
        
    }
   // monochrome = true,                            // Removes unreadable characters from console output
  //  dryRun = false                              // true = checks mapping without executing steps
    //tags = "@Smoke"                               // (Optional) Runs scenarios having @Smoke tag
)



public class imdbRunner {

}

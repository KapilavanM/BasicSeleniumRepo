package runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
import io.cucumber.testng.CucumberOptions.SnippetType;

@CucumberOptions(
		features= {"src/test/java/features/Login.feature"},
		glue="stepDefintions",
		dryRun=false,
		monochrome=true,
		snippets=SnippetType.CAMELCASE)
public class Runner extends AbstractTestNGCucumberTests{

}

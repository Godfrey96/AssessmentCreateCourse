package Runner;

import org.junit.platform.suite.api.ConfigurationParameter;
import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;

import static io.cucumber.junit.platform.engine.Constants.FILTER_TAGS_PROPERTY_NAME;
import static io.cucumber.junit.platform.engine.Constants.GLUE_PROPERTY_NAME;

@Suite
@IncludeEngines("cucumber")
@SelectPackages("Features")
@ConfigurationParameter(key = GLUE_PROPERTY_NAME, value = "Steps")
@ConfigurationParameter(key = FILTER_TAGS_PROPERTY_NAME, value = "@login")

public class NdosiAutomationTestRunner {
}

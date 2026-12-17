package tr.edu.subu.bil002.runner;

import org.junit.platform.suite.api.*;

@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
@ConfigurationParameter(key = "cucumber.glue", value = "tr.edu.subu.bil002.stepdefs")
@ConfigurationParameter(key = "cucumber.plugin", value = "pretty,html:target/cucumber.html,json:target/cucumber.json")
public class CucumberTestRunner {}

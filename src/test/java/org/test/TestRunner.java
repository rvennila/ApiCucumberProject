package org.test;

import org.junit.AfterClass;
import org.junit.runner.RunWith;
import org.report.ReportClass;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;

@RunWith(Cucumber.class)
@CucumberOptions(features="C:\\Users\\Star\\NewEclipseWorkspace\\APIwithscenario\\src\\test\\resources\\Feature\\Sample.feature",glue="org.step",
plugin= {"pretty","html:C:\\Users\\Star\\NewEclipseWorkspace\\APIwithscenario\\target\\Report\\Requres_GET_Report.html"})
public class TestRunner {

	@AfterClass
	
	public static void afterclass() {
		ReportClass.generatereport("C:\\Users\\Star\\NewEclipseWorkspace\\APIwithscenario\\target\\Report\\Requres_GET_Report.html");
		
	}
}

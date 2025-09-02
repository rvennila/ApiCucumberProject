package org.report;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import net.masterthought.cucumber.Configuration;
import net.masterthought.cucumber.ReportBuilder;
public class ReportClass {

	
	public static void generatereport(String reportfile) {
		File f=new File("C:\\Users\\Star\\NewEclipseWorkspace\\APIwithscenario\\target\\Report");
		Configuration configuration=new Configuration(f,"Reques_API_Automation_Website");
		configuration.addClassifications("Browser","Chrome");
		configuration.addClassifications("Version","7.15.0");
		configuration.addClassifications("Java-JDK version","JDK-11");
		configuration.addClassifications("OS","Windows");
		
		List<String> li=new ArrayList<String>();
		li.add(reportfile);
		
		ReportBuilder reportbuilder=new ReportBuilder(li,configuration);
		reportbuilder.generateReports();
		
		
		
		
		
	}
}

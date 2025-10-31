package com.smws.vtiger.runner;

import com.smws.vtiger.testscripts.CampaignsAutomationScripts;
import com.smws.vtiger.testscripts.LeadsAutomationScripts;

public class TestScriptRunner {
	
	public static void main(String[] args) {
		
		LeadsAutomationScripts as= new LeadsAutomationScripts();
		as.testLeadCreationWithRequiredFieldsOnly();
		as.testLeadCreationWithoutRequiredFieldsOnly();
		
		
		CampaignsAutomationScripts cas =new CampaignsAutomationScripts();
	
	}

}

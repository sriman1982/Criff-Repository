package com.springboot.sqlserver.entity;

public class ScoreFactorCode {

	public static String factorCodes(String description) {
		switch (description) {
		case "SF01":
			description = "No/minimal recent missed payments";break;
		case "SF02":
			description = "Very recent delinquency observed";break;
		case "SF03":
			description = "No/minimal missed payments in recent past";break;
		case "SF04":
			description = "Delinquency observed in recent past";break;
		case "SF05":
			description = "No/minimal missed payments in the past";break;
		case "SF06":
			description = "Delinquency observed in the past";break;
		case "SF07":
			description = "No/minimal missed payments observed historically";break;
		case "SF08":
			description = "Delinquency observed historically";break;
		case "SF09":
			description = "No/minimal missed payments in recent past across instalment loans";break;
		case "SF10":
			description = "Delinquency observed in recent past across instalment loans";break;
		case "SF11":
			description = "Normal proportion of outstanding balance to disbursed amount";break;
		case "SF12":
			description = "Substantial proportion of outstanding balance to disbursed amount";break;
		case "SF13":
			description = "Consistent decrease in outstanding balance on self/overall instalment loans in recent past";break;
		case "SF14":
			description = "Current balance build-up on self/overall instalment loans in recent past";break;
		case "SF15":
			description = "Consistent decrease in outstanding balance on self/overall instalment loans in the past";break;
		case "SF16":
			description = "Current balance build-up on self/overall instalment loans in the past";break;
		case "SF17":
			description = "Consistent decrease in outstanding balance on self/overall instalment loans historically";break;
		case "SF18":
			description = "Current balance build-up on self/overall instalment loans historically";break;
		case "SF19":
			description = "Recent credit utilization on self/overall accounts is consistent";break;
		case "SF20":
			description = "Recent credit utilization on self/overall accounts is consistently high";break;
		case "SF21":
			description = "Considerably high credit age of open contracts";break;
		case "SF22":
			description = "Relatively low credit age of open contracts";break;
		case "SF23":
			description = "Decent utilization of credit limit on self/overall revolving accounts";break;
		case "SF24":
			description = "Considerably high utilization of credit limit on self/overall revolving accounts";break;
		case "SF25":
			description = "Decent number of self/overall loans disbursed in the past";break;
		case "SF26":
			description = "Considerably high number of self/overall loans disbursed in the past";break;
		case "SF27":
			description = "Disbursed amount of general instalment loans is adequate";break;
		case "SF28":
			description = "Disbursed amount of general instalment loans may induce stress";break;
		case "SF29":
			description = "None/too few active accounts";break;
		case "SF30":
			description = "Considerably high proportion of active contracts";break;
		case "SF31":
			description = "Normal proportion of active contracts";break;
		}
		return description;
	}
	
}

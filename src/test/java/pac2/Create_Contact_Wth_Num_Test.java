package pac2;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Create_Contact_Wth_Num_Test {
	@Test(dataProvider = "getData")
	public void createCampaignTest(String firstName , String lastName , long phoneNumber) {
		
		System.out.println("FirstName :"+ firstName + "LastName :"+ lastName + "PhoneNumber :"+ phoneNumber);
	}
	
	@DataProvider
	public Object[][] getData() {
		
		Object[][] obj = new Object[3][3];
		obj[0][0] = "Deepak";
		obj[0][1] = "Hr";
		obj[0][2] = 8745965255l;
		
		obj[1][0] = "Raj";
		obj[1][1] = "Vishnu";
		obj[1][2] = 8745236988l;
		
		obj[2][0] = "Rajesh";
		obj[2][1] = "Gowda";
		obj[2][2] = 8745216596l;
		
		return obj;
		
	}

}

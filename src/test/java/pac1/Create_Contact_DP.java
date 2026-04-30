package pac1;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Create_Contact_DP {
	@Test(dataProvider = "getData")
	public void createContactTest(String firstName, String lastName) {
		System.out.println("FirstNAme :"+ firstName +", LastName:" + lastName);
	}
	
	@DataProvider
	public Object[][] getData() {
		Object[][] objArr=new Object[3][2];
		objArr[0][0]="manu";
		objArr[0][1]="HR";
		
		objArr[1][0]="meena";
		objArr[1][1]="HD";
		
		objArr[2][0]="anu";
		objArr[2][1]="shree";
		return objArr;
		
	}

}



package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {
	
	@DataProvider(name="LoginData")
	public String[][] getData() throws IOException {

	    String path = "./TestData/login_test_data.xlsx";

	    ExcelUtitlities utility = new ExcelUtitlities(path);

	    int row = utility.getRowCount("LoginData");
	    int col = utility.getColCount("LoginData");

	    String[][] logindata = new String[row][col];

	    for(int i = 1; i <= row; i++) {

	        for(int j = 0; j < col; j++) {

	            logindata[i-1][j] = utility.getCellData("LoginData", i, j);

	        }
	    }

	    return logindata;
	}
}

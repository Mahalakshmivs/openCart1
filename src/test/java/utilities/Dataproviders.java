package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class Dataproviders {
	
	
	@DataProvider(name="logindataprovider")
	public String[][] getdata() throws IOException
	
	{
		String path=".\\testData\\Opencart_LoginData.xlsx"; // setting a path 
		ExcelUtility utl=new ExcelUtility(path);
		int totalrows=utl.getRowCount("sheet1");
		int totalcols=utl.getCellCount("sheet1",1);
		
		String Logindata[][]=new String[totalrows][totalcols];
		for(int i=1;i<=totalrows;i++) {
			for(int j=0;j<totalcols;j++) {
				Logindata[i-1][j]=utl.getCellData("sheet1", i, j);
			}
		}
	
		return Logindata;
		
		
	}

}

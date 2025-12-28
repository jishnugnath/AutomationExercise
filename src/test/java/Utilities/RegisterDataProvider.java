package Utilities;

import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.DataProvider;

public class RegisterDataProvider {
	public Properties p;
	//DataProvider 1
	@DataProvider(name="RegisterData")
	public String[][] getData() throws IOException
	{
		//String path=".\\TestData\\TestDataLogin.xlsx";
		FileReader file= new FileReader(".//src/test/resources/config.properties");
		p=new Properties();
		p.load(file);
		String path=p.getProperty("path");
		String sheetname=p.getProperty("sheet");
		ExcelUtility ut=new ExcelUtility(path);
		int rownum= ut.getRowCount(sheetname);
		int columnnum=ut.getCellCount(sheetname,0);
		String data[][]=new String[rownum][columnnum];
		for(int i=1;i<=rownum;i++)
		{
			for(int j=0;j<columnnum;j++)
			{
				data[i-1][j]=ut.getCellData(sheetname,i,j);
			}
		}
		return data;
		
	}
}


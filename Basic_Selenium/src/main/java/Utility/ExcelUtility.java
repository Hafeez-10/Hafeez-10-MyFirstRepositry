package Utility;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.security.PublicKey;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


public class ExcelUtility {

	public String getDataFromExcel(String sheetname,int row,int cell) throws Exception {
		
		FileInputStream fis=new FileInputStream("./TestData/TestExcelData.xlsx");
		
		Workbook wb=WorkbookFactory.create(fis);
		
		String data=wb.getSheet(sheetname).getRow(row).getCell(cell).toString();
		
		return data;
		
	}
	
}

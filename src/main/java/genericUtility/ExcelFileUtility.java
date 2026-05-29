package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelFileUtility {
	public String toReadDataFromExcelFile(String sheetName, int rowNo, int cellNo) throws Throwable {
		//FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xlsx");
		FileInputStream fis = new FileInputStream("C:\\Users\\rohit\\OneDrive\\Desktop\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNo).getCell(cellNo).getStringCellValue();
		return data;
	}
}

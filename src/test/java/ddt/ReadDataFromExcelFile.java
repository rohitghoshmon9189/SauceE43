package ddt;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcelFile {
	public static void main(String[] args) throws Throwable {
		//FileInputStream fis = new FileInputStream("./src/test/resources/TestData.xlsx"); //due to excel file corrupt using desktop
		FileInputStream fis = new FileInputStream("C:\\Users\\rohit\\OneDrive\\Desktop\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Products");
		Row r = sh.getRow(1);
		//Cell c = r.getCell(2);
		//String prodName = c.getStringCellValue();
		String prodName = r.getCell(2).getStringCellValue(); //method chaining
		System.out.println(prodName);
	}
}

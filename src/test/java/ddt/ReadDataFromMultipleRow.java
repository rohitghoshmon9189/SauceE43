package ddt;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromMultipleRow {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis1 = new FileInputStream("./src/test/resources/TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Cart");
		int rowCount = sh.getLastRowNum();
		
		for(int i=1;i<=rowCount;i++) {
			String prodCategory = sh.getRow(i).getCell(0).getStringCellValue();
			String price = sh.getRow(i).getCell(1).getStringCellValue();
			System.out.println(prodCategory + " --- " + price);
		}
	}
}

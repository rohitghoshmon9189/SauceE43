package ddt;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataToExcel {
	public static void main(String[] args) throws Throwable {
		FileInputStream fis1 = new FileInputStream("C:\\Users\\rohit\\OneDrive\\Desktop\\TestData.xlsx");
		Workbook wb = WorkbookFactory.create(fis1);
		Sheet sh = wb.getSheet("Products");
		Row r = sh.getRow(1);
		Cell c = r.createCell(3);
		c.setCellValue("Hii");
		
		FileOutputStream fos = new FileOutputStream("C:\\Users\\rohit\\OneDrive\\Desktop\\TestData.xlsx");
		wb.write(fos);
		wb.close();
	}
}

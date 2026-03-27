package ddt;


import java.io.FileInputStream;

import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;


public class ReadFromExcelFile {
	@Test
	public void readExcel() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Arti\\selenium excelfile\\loginCredential.xlsx");
	   Workbook	wb = WorkbookFactory.create(fis);
	   Sheet sh = wb.getSheet("Sheet1");
	   String email = sh.getRow(0).getCell(0).toString();
	   System.out.println(email);
	   String pwd = sh.getRow(0).getCell(1).toString();
	   System.out.println(pwd);

	   String email1 = sh.getRow(1).getCell(0).toString();
	   System.out.println(email1);

	   String pwd1 = sh.getRow(1).getCell(1).toString();
	   System.out.println(pwd1);

	   String email2 = sh.getRow(2).getCell(0).toString();
	   System.out.println(email2);

	   String pwd2 = sh.getRow(2).getCell(1).toString();
	   System.out.println(pwd2);



		
	}

}

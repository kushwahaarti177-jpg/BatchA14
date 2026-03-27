package ddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReverseString {
	@Test
	public void readExcel() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Arti\\selenium excelfile\\loginCredential.xlsx");
	   Workbook	wb = WorkbookFactory.create(fis);
	   Sheet sh = wb.getSheet("Sheet5");
		int row = sh.getPhysicalNumberOfRows();
		int colum = sh.getRow(0).getPhysicalNumberOfCells();
		List<String> string = new ArrayList<>();
		
	
	
		
		for(int i =0;i<row;i++) {
			String rev = "";
			for(int j =0;j<colum;j++) {
				String str= sh.getRow(i).getCell(j).toString();
				System.out.println(str);
				for(int k=str.length()-1;k>=0;k--) {
					rev +=str.charAt(k);
					
					
				}
				
			}
			string.add(rev);
		}
		
		System.out.println(string);
	}

}

package ddt;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Printodd {
	@Test
	public void readExcel() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Arti\\selenium excelfile\\loginCredential.xlsx");
	   Workbook	wb = WorkbookFactory.create(fis);
	   Sheet sh = wb.getSheet("Sheet4");
		int row = sh.getPhysicalNumberOfRows();
		int colum = sh.getRow(0).getPhysicalNumberOfCells();
		 List<Integer> list = new ArrayList<>();
		 List<Integer> list2 = new ArrayList<>();


		 for(int i =0;i<row;i++) {
			 for(int j=0;j<colum;j++) {
				 int num = (int)sh.getRow(i).getCell(j).getNumericCellValue();
				 if(num%2==0) 
					 list.add(num);
					 
				 else 
					 list2.add(num);

				 
			 } 
			 }
			// System.out.println("Even"+list);
			// System.out.println("Odd"+list2);
             
			 //for prime num
			 List<Integer> list3 = new ArrayList<>();
			
                        int cnt =0;
			 for(int i =0;i<row;i++) {
				 for(int j=0;j<colum;j++) {
					 int num = (int)sh.getRow(i).getCell(j).getNumericCellValue();
					 for(int k=1;k<colum;k++) {
					 if(num%k==0) {
						 cnt++;
					 } 
					 }
					   if(cnt==2)
						 list3.add(num);
						 
					 
					 }
				 } 
				 
			 System.out.println("prime"+list3);
			
		 }
	}

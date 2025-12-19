package ddt_Scripts;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class HandlingExcel {

	public static void main(String[] args) throws EncryptedDocumentException, FileNotFoundException, IOException 
	{   
		  Workbook book = WorkbookFactory.create(new FileInputStream("src/test/resources/DataDrivenExcelSheet.xlsx")); 
		  
		  Row r = book.getSheet("Sheet1").getRow(0);  
		  String cell1 = r.getCell(0).toString(); 
		  String cell2 = r.getCell(1).toString();
		  
		  Row r1 = book.getSheet("Sheet1").getRow(1);
		  String cell3 = r1.getCell(0).toString(); 
		  String cell4 = r1.getCell(1).toString();
		  
		  System.out.println(cell1);
		  System.out.println(cell2);
		  System.out.println(cell3);
		  System.out.println(cell4);
		  
	}

}

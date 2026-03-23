package com.ExcelDta;

import java.io.File;
import java.io.IOException;

import org.apache.poi.openxml4j.exceptions.InvalidFormatException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Excel1 {
	public static String getTestData1(int rowNumber, int cellNumber) throws InvalidFormatException, IOException  {

		// Create File class object.
		
		File file = new File("D:\\JAVA stuff\\Excel files\\Fbexcelsheet1.xlsx");

		// Create Workbook object.
		
		
		XSSFWorkbook book = new XSSFWorkbook(file);
			Sheet sheet =	book.getSheetAt(0);
		return 	sheet.getRow(rowNumber).getCell(cellNumber).getStringCellValue();

			

		
		

		

	}

}

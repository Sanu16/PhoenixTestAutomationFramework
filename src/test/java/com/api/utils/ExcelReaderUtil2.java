package com.api.utils;

import java.io.IOException;
import org.apache.poi.ss.usermodel.Cell;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import com.api.request.model.UserCredentials;

public class ExcelReaderUtil2 {
	private ExcelReaderUtil2() {

	}

	public static Iterator<UserCredentials> loadTestData()  {
		// APACHE POI OOXML LIB

		InputStream is = Thread.currentThread().getContextClassLoader()
				.getResourceAsStream("testData/PhoenixTestData.xlsx");

		XSSFWorkbook myWorkBook = null;
		try {
			myWorkBook = new XSSFWorkbook(is);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		// focus on sheet

		XSSFSheet mySheet = myWorkBook.getSheet("LoginTestData");

		XSSFRow myRow;
		XSSFCell myCell;

		// -->Read the excle file and Store the data in the ArrayList<UserCredentials>
		// I want to know the INDEXES for the username and password in our sheet

		XSSFRow headerRows = mySheet.getRow(0);
		int userNameIndex = -1;
		int passWordIndex = -1;
		for (Cell cell : headerRows) {
			if (cell.getStringCellValue().trim().equalsIgnoreCase("username")) {
				userNameIndex = cell.getColumnIndex();
			}
			if (cell.getStringCellValue().trim().equalsIgnoreCase("password")) {
				passWordIndex = cell.getColumnIndex();
			}
		}

		int lastRowIndex = mySheet.getLastRowNum();
		XSSFRow rowData;
		UserCredentials userCredentials;
		ArrayList<UserCredentials> userList = new ArrayList<UserCredentials>();
		for (int rowIndex = 1; rowIndex <= lastRowIndex; rowIndex++) {
			rowData = mySheet.getRow(rowIndex);
			userCredentials = new UserCredentials(rowData.getCell(userNameIndex).toString(),
					rowData.getCell(passWordIndex).toString());
			userList.add(userCredentials);
		}
		return userList.iterator();

	}
}

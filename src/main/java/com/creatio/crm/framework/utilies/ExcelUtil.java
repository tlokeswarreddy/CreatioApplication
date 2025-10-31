package com.creatio.crm.framework.utilies;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {

	public static List<Map<String, String>> readData(String fileName, String sheetName) {

		List<Map<String, String>> data = new ArrayList<Map<String, String>>();

		try {
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/TestData/" + fileName);

			XSSFWorkbook wb = new XSSFWorkbook(fis);

			XSSFSheet sh = wb.getSheet(sheetName);

			int totalrows = sh.getPhysicalNumberOfRows();
			int totalColumns = sh.getRow(0).getPhysicalNumberOfCells();

			for (int r = 1; r < totalrows; r++) {

				Map<String, String> rowData = new HashMap<String, String>();

				for (int c = 0; c < totalColumns; c++) {

					String key = sh.getRow(0).getCell(c).getStringCellValue();

					String value = sh.getRow(r).getCell(c).getStringCellValue();
					rowData.put(key, value);

				}
				data.add(rowData);

			}

		} catch (FileNotFoundException e) {

			System.out.println("Filepath is incorrect");

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}

		return data;

	}

	public static String[][] readExcelData(String fileName, String sheetTabName) {

		String[][] data = null;

		try {
			FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "/TestData/" + fileName);

			XSSFWorkbook wb = new XSSFWorkbook(fis);

			XSSFSheet sh = wb.getSheet(sheetTabName);
			System.out.println(wb.getNumberOfSheets());
			if (sh == null) {
				System.out.println("❌ Sheet '" + sheetTabName + "' not found in Excel file: " + fileName);
				System.out.println("✅ Available sheets are:");
				for (int i = 0; i < wb.getNumberOfSheets(); i++) {
					System.out.println("➡ " + wb.getSheetName(i));
				}
				wb.close();
				throw new RuntimeException("Sheet not found: " + sheetTabName);
			}

			int totalrows = sh.getPhysicalNumberOfRows();
			int totalColumns = sh.getRow(0).getPhysicalNumberOfCells();

			data = new String[totalrows][totalColumns];

			for (int r = 0; r < totalrows; r++) {

				for (int c = 0; c < totalColumns; c++) {

					data[r][c] = sh.getRow(r).getCell(c).getStringCellValue();

				}

			}

		} catch (FileNotFoundException e) {

			e.printStackTrace();
		} catch (IOException e) {

			e.printStackTrace();
		}

		return data;

	}

}

package common;

import java.io.File;
import java.io.FileInputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility extends ConfigReader {

	public static String getCell(int rowNumber, int cellNumber) throws Exception {

		File file = new File(".//InputData//TestData.xlsx");
		FileInputStream fileInputStream = new FileInputStream(file);
		Workbook workbook = new XSSFWorkbook(fileInputStream);
		Sheet sheet = workbook.getSheet("Login");
		Row row = sheet.getRow(rowNumber);
		Cell cell = row.getCell(cellNumber);
		// String value= cell.getStringCellValue();

		// System.out.println(cell);

		return cell.getStringCellValue();

	}

	public static void main(String[] args) throws Exception {
		ExcelUtility.getCell(1, 1);
	}

}

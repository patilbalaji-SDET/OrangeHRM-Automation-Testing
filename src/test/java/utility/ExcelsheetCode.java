
package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.DataProvider;

public class ExcelsheetCode {

	@DataProvider(name = "addProducts")
	public Object[][] addProducts() throws EncryptedDocumentException, IOException {

		String filePath = "C:\\Users\\Om computers\\eclipse-workspace\\OrangeHRM\\test-output\\Excelsheet\\testdata.xlsx";

		FileInputStream f1 = new FileInputStream(filePath);
		Workbook wb = WorkbookFactory.create(f1);

		Sheet sheet = wb.getSheet("users");

		int rowCount = sheet.getLastRowNum();
		int colCount = sheet.getRow(0).getLastCellNum();

		Object[][] data = new Object[rowCount][colCount];

		for (int i = 1; i <= rowCount; i++) {
			for (int j = 0; j < colCount; j++) {

				data[i - 1][j] = sheet.getRow(i).getCell(j).toString();
			}
		}

		wb.close();
		f1.close();

		return data;
	}

	@DataProvider(name = "adminUsers")
	public Object[][] adminUsers() throws EncryptedDocumentException, IOException {

		String filePath = "C:\\Users\\Om computers\\eclipse-workspace\\OrangeHRM\\test-output\\Excelsheet\\testdata.xlsx";

		try (FileInputStream f1 = new FileInputStream(filePath); Workbook wb = WorkbookFactory.create(f1)) {

			Sheet sheet = wb.getSheet("adminUsers");

			if (sheet == null) {
				throw new RuntimeException("adminUsers sheet not found");
			}

			int rowCount = sheet.getLastRowNum();

			Object[][] data = new Object[rowCount][1];

			DataFormatter formatter = new DataFormatter();

			for (int i = 1; i <= rowCount; i++) {

				data[i - 1][0] = formatter.formatCellValue(sheet.getRow(i).getCell(0));
			}

			return data;
		}
	}

	@DataProvider(name = "leaveData")
	public Object[][] leaveData() throws EncryptedDocumentException, IOException {

		String filePath = "C:\\Users\\Om computers\\eclipse-workspace\\OrangeHRM\\test-output\\Excelsheet\\testdata.xlsx";

		try (FileInputStream f1 = new FileInputStream(filePath); Workbook wb = WorkbookFactory.create(f1)) {

			Sheet sheet = wb.getSheet("leaveData");

			if (sheet == null) {
				throw new RuntimeException("leaveData sheet not found");
			}

			int rowCount = sheet.getLastRowNum();
			Object[][] data = new Object[rowCount][4];

			DataFormatter formatter = new DataFormatter();

			for (int i = 1; i <= rowCount; i++) {

				data[i - 1][0] = formatter.formatCellValue(sheet.getRow(i).getCell(0));

				data[i - 1][1] = formatter.formatCellValue(sheet.getRow(i).getCell(1));

				data[i - 1][2] = formatter.formatCellValue(sheet.getRow(i).getCell(2));

				data[i - 1][3] = formatter.formatCellValue(sheet.getRow(i).getCell(3));
			}

			return data;
		}
	}

	@DataProvider(name = "directoryData")
	public Object[][] directoryData() throws EncryptedDocumentException, IOException {

		String filePath = "C:\\Users\\Om computers\\eclipse-workspace\\OrangeHRM\\test-output\\Excelsheet\\testdata.xlsx";

		try (FileInputStream f1 = new FileInputStream(filePath); Workbook wb = WorkbookFactory.create(f1)) {

			Sheet sheet = wb.getSheet("directoryData");

			if (sheet == null) {
				throw new RuntimeException("directoryData sheet not found");
			}

			int rowCount = sheet.getLastRowNum();

			Object[][] data = new Object[rowCount][1];

			DataFormatter formatter = new DataFormatter();

			for (int i = 1; i <= rowCount; i++) {

				data[i - 1][0] = formatter.formatCellValue(sheet.getRow(i).getCell(0));
			}

			return data;
		}
	}
}

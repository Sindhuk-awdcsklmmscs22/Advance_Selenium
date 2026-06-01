package advance;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadMultipleDataFromRowExcel {

	@Test
	public void readDataFromExcel() throws Throwable {
		FileInputStream fis = new FileInputStream("./testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		int rowIndex = 1;
		int colCount = wb.getSheet("org").getRow(rowIndex).getPhysicalNumberOfCells();
		for (int i = 0; i <colCount ; i++) {
			String data = wb.getSheet("org").getRow(rowIndex).getCell(i).toString();
			System.out.println(data);
		}
	}
}

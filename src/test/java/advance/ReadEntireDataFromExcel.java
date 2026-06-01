package advance;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadEntireDataFromExcel {

	@Test
	public void readDataFromExcel() throws Throwable {

		FileInputStream fis = new FileInputStream("./testdata/testScriptData.xlsx");
		Workbook wb = WorkbookFactory.create(fis);

		int rowCount = wb.getSheet("org").getLastRowNum();

		for (int i = 0; i <= rowCount; i++) {
			Row row = wb.getSheet("org").getRow(i);
			if (row != null) {
				int colCount = row.getPhysicalNumberOfCells();
				for (int j = 0; j < colCount; j++) {
					Cell cell = row.getCell(j);
					if (cell != null) {
						String data = cell.toString();
						System.out.print(data + "\t");
					} else {
						System.out.print("NULL\t"); 
					}
				}
				
				System.out.println();
			}
		}
	}

}

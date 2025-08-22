package datadriven;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.util.NumberToTextConverter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class exceldatadriven {
	
	public ArrayList<String> getdata(String testcasename) throws IOException {
		//XSSFWorkbook supports filei/pstream argument
				ArrayList<String> list=new ArrayList<String>();
				
				FileInputStream stream=new FileInputStream(reusable.getpth());
				
				XSSFWorkbook workbook=new XSSFWorkbook(stream);
				
				int sheets=workbook.getNumberOfSheets();
				for(int i=0; i<sheets;i++) {
					
					if(workbook.getSheetName(i).equalsIgnoreCase("sheet1")) {
						
						XSSFSheet sheet=workbook.getSheetAt(i);
						Iterator<Row> rows=sheet.iterator();  
						//sheet-collection of rows. Iterator is java's collection.To iterate each and every row in the sheet
						Row firstrow=rows.next();
						//Moves to Row 0 — your first row
						Iterator<Cell> cells=firstrow.cellIterator();//after creating iterator iterator positioned in -1 index before the first cell or row
						//Row-collection of cells.To iterate each and every cells in the row
						int k=0;
						int column=0;
						while(cells.hasNext()) {//checks if there is any cell to read 
							Cell desireecell=cells.next();//the iterator is positioned in 0th index(returns the cell object)
							if(desireecell.getStringCellValue().equalsIgnoreCase("TestCases")) {
								column=k;
								}
							k++;
						}
						System.out.println(column);
						//once column is identified, scan the entire column and grab the purchase testcase row
						while(rows.hasNext()) {
							Row purchaselogicrow=rows.next();
							if(purchaselogicrow.getCell(column).getStringCellValue().equalsIgnoreCase(testcasename)){
								// it searches the word "purchase" only within the "TestCases" column, row by row
								//row.getCell(0)-Just one cell from one row (column index 0)
								
								Iterator<Cell> purchasecell=purchaselogicrow.cellIterator();
								
								while(purchasecell.hasNext())
								{
									Cell c1=purchasecell.next();
									if(c1.getCellType()==CellType.STRING) {
										list.add(c1.getStringCellValue());
									}
									else{
										list.add(NumberToTextConverter.toText(c1.getNumericCellValue()));
									}
									
									
								}
								
							}
							
							
							
						}
					
					}
					
				
					
					
					
				}
				return list;
			

		
	}
	
	
	

	

}

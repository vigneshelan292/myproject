package library;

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

public class datadriven {
	
	public static ArrayList<String> getdata(String sheetname,String TestCaseName) throws IOException {
		
		ArrayList<String> list=new ArrayList<>();
		
		FileInputStream f1=new FileInputStream(datafile.getdatafile());
		XSSFWorkbook book=new XSSFWorkbook(f1);
		int sheets=book.getNumberOfSheets();
		for(int i=0;i<sheets;i++) {
			if(book.getSheetName(i).equalsIgnoreCase(sheetname)) {
				XSSFSheet sheet=book.getSheetAt(i);
				Iterator<Row> row=sheet.iterator();
				Row firstrow=row.next();
				Iterator<Cell>cell=firstrow.cellIterator();
				int k=0;
				int column=0;
				while(cell.hasNext()) {
					Cell firstcell=cell.next();
					if(firstcell.getStringCellValue().trim().equalsIgnoreCase(TestCaseName)) {
						column=k;
						break;
						
					}
					k++;
				}
				System.out.println(column);
				while(row.hasNext()) {
					Row secondrow=row.next();
					if(secondrow.getCell(column).getStringCellValue().equalsIgnoreCase("Addbook")){
						Iterator<Cell> nextcell=secondrow.cellIterator();
						while(nextcell.hasNext()) {
							Cell secondcell=nextcell.next();
							if(secondcell.getCellType()==CellType.STRING) {
								list.add(secondcell.getStringCellValue());
							}
							else {
						
								list.add(NumberToTextConverter.toText(secondcell.getNumericCellValue()));
							
						}
						
						
						
					}
				}
					
				
			
				
				
				
			}
		}
		}
		return list;
		
		
		
		
		
		
		
		
		
		
		
		
		}
	

	public static void main(String[] args) throws IOException {
		
		getdata("ResAssured", "S.NO");
		
		}

}

package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtitlities {
	public FileInputStream fi;
	String path;

	public ExcelUtitlities(String path) {
		this.path=path;
	}
	
	public int getRowCount(String sheetName) throws IOException {
		fi=new FileInputStream(path);
		XSSFWorkbook wk=new XSSFWorkbook(fi);
		XSSFSheet sh=wk.getSheet(sheetName);
		int row=sh.getLastRowNum();
		wk.close();
		fi.close();
		return row;
		
	}
	public int getColCount(String sheetName) throws IOException {
		fi=new FileInputStream(path);
		XSSFWorkbook wk=new XSSFWorkbook(fi);
		XSSFSheet sh=wk.getSheet(sheetName);
		int col=sh.getRow(1).getLastCellNum();
		wk.close();
		fi.close();
		return col;
		
	}
	
	public String getCellData(String sheetName, int rownum, int colnum) throws IOException {

	    fi = new FileInputStream(path);
	    XSSFWorkbook wk = new XSSFWorkbook(fi);
	    XSSFSheet sh = wk.getSheet(sheetName);

	    XSSFRow row = sh.getRow(rownum);
	    XSSFCell cell = row.getCell(colnum);

	    String data = cell.toString();

	    wk.close();
	    fi.close();

	    return data;
	}

}

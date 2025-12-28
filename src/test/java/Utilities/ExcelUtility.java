package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	String path;
	FileInputStream fis;
	FileOutputStream fos;
	XSSFWorkbook workbook;
	XSSFSheet sheet;
	XSSFRow row;
	XSSFCell cell;
	XSSFCellStyle style;
	public ExcelUtility(String path)
	{
		this.path= path;
	}
	public int getRowCount(String sheetname) throws IOException
	{
		fis=new FileInputStream(path);
		workbook=new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheetname);
		int rowcount=sheet.getLastRowNum();
		workbook.close();
		fis.close();
		return rowcount;
	}
	public int getCellCount(String sheetname,int rowno) throws IOException
	{
		fis=new FileInputStream(path);
		workbook=new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheetname);
		row=sheet.getRow(rowno);
		int cellcount=row.getLastCellNum();
		workbook.close();
		fis.close();
		return cellcount;
	}
	public String getCellData(String sheetname,int row,int column) throws IOException
	{
		fis=new FileInputStream(path);
		workbook=new XSSFWorkbook(fis);
		sheet=workbook.getSheet(sheetname);
		this.row=sheet.getRow(row);
		cell=this.row.getCell(column);
		DataFormatter format=new DataFormatter();
		String Data=format.formatCellValue(cell);
		return Data;
		}
	public void setCellData(String sheetname,int rownum,int columnnum,String details) throws IOException
      {
		File f=new File(path);
		//If file exist in the path
		if(f.exists()==true)
		{
			fis=new FileInputStream(path);
			workbook=new XSSFWorkbook(fis);
		}
		//If file doesn't exist in the path
		else
			workbook=new XSSFWorkbook();
		//If sheet doesn't exist
		if(workbook.getSheetIndex(sheetname)==-1)
		workbook.createSheet(sheetname);
		sheet=workbook.getSheet(sheetname);
		//if row doesn't exist
		if(sheet.getRow(rownum)==null)
		sheet.createRow(rownum);
		row=sheet.getRow(rownum);
		cell=row.createCell(columnnum);
		cell.setCellValue(details);
		fos=new FileOutputStream(path);
		workbook.write(fos);
		workbook.close();
		fis.close();
		fos.close();
		
      }
	  public void FillGreenColour(String sheetname,int rownum, int columnnum) throws IOException
	  {
		  fis=new FileInputStream(path);
			workbook=new XSSFWorkbook(fis);
			sheet=workbook.getSheet(sheetname);
			row=sheet.getRow(rownum);
			cell=row.getCell(columnnum);
			style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cell.setCellStyle(style);
			workbook.write(fos);
			workbook.close();
			fis.close();
			fos.close();
			
	  }
	  public void FillRedColour(String sheetname,int rownum, int columnnum) throws IOException
	  {
		  fis=new FileInputStream(path);
			workbook=new XSSFWorkbook(fis);
			sheet=workbook.getSheet(sheetname);
			row=sheet.getRow(rownum);
			cell=row.getCell(columnnum);
			style = workbook.createCellStyle();
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cell.setCellStyle(style);
			workbook.write(fos);
			workbook.close();
			fis.close();
			fos.close();
			
	  }
	}

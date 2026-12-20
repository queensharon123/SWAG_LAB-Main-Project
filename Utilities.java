//package utilitiespkg;
//
//import java.io.FileInputStream;
//
//import org.apache.poi.ss.usermodel.CellType;
//import org.apache.poi.xssf.usermodel.XSSFCell;
//import org.apache.poi.xssf.usermodel.XSSFWorkbook;
//
//public class Utilities {
//   public static String getCellValue(String xl,String Sheet,int r,int c) {
//	  try {
//		  FileInputStream fi = new FileInputStream(xl);
//		  
//		  XSSFWorkbook wb = new XSSFWorkbook(fi);
//		  XSSFCell cell = wb.getSheet(Sheet).getRow(r).getCell(c);
//		  
//		  if(cell.getCellType()==CellType.STRING) {
//			  return cell.getStringCellValue();
//		  }
//		  else {
//			  return cell.getRawValue();
//		  }
//		  }
//		   catch(Exception e) {
//			   return "";
//		   }
//	  }
//   public static int getRowCount(String xl,String Sheet)
//   {
//	 try { 
//		 FileInputStream fi = new FileInputStream(xl);
//		  
//		  XSSFWorkbook wb = new XSSFWorkbook(fi);
//		  return wb.getSheet(Sheet).getLastRowNum();
//	 }
//	 catch(Exception e) {
//		 return 0;
//	 }
//   }
//   public static int getCellCount(String xl,String Sheet,int r) {
//	   try {
//		   FileInputStream fi = new FileInputStream(xl);
//			  
//			  XSSFWorkbook wb = new XSSFWorkbook(fi);
//			  return wb.getSheet(Sheet).getRow(r).getLastCellNum();
//	   }
//	   catch(Exception e) {
//			 return 0;
//		 }
//	   }
//   
//   }

 package utilitiespkg;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.poi.ss.usermodel.Sheet;

public class Utilities {

    public static String getCellValue(String xl, String Sheet, int r, int c) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            XSSFCell cell = wb.getSheet(Sheet).getRow(r).getCell(c);

            if (cell == null) return "";

            if (cell.getCellType() == CellType.STRING) {
                return cell.getStringCellValue();
            } else if (cell.getCellType() == CellType.NUMERIC) {
                return String.valueOf(cell.getNumericCellValue());
            } else {
                return cell.toString();
            }
        } catch (IOException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static int getRowCount(String xl, String Sheet) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            return wb.getSheet(Sheet).getLastRowNum();
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }

    public static int getCellCount(String xl, String Sheet, int r) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            return wb.getSheet(Sheet).getRow(r).getLastCellNum();
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    
    public static int getPhysicalRowCount(String xl, String sheetName) {
        try (FileInputStream fi = new FileInputStream(xl);
             XSSFWorkbook wb = new XSSFWorkbook(fi)) {

            Sheet sheet = wb.getSheet(sheetName);
            return sheet.getPhysicalNumberOfRows(); // actual non-empty rows
        } catch (IOException e) {
            e.printStackTrace();
            return 0;
        }
    }
    
    
    
}
  


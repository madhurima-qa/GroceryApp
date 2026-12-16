package Groceryapp_Utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class Excel_Utility {
	static FileInputStream f;
    static XSSFWorkbook w;
    static XSSFSheet sh;

    public static String readStringData(int row, int col,String sheet) throws IOException {

        f = new FileInputStream(Constant.EXCELFILEPATH);
        w = new XSSFWorkbook(f);
        sh = w.getSheet(sheet);
        XSSFRow r = sh.getRow(row);
        XSSFCell c = r.getCell(col);
        //String val = c.getStringCellValue();

        //w.close();
        //f.close();

        return c.getStringCellValue();
    }

    public static String readIntegerData(int row, int col,String sheet) throws IOException {

        f = new FileInputStream(Constant.EXCELFILEPATH);
        w = new XSSFWorkbook(f);
        sh = w.getSheet(sheet);
        XSSFRow r = sh.getRow(row);
        XSSFCell c = r.getCell(col);
        int val = (int) c.getNumericCellValue();

        //w.close();
        //f.close();

        return String.valueOf(val);
    }

}



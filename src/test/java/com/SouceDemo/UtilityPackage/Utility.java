package com.SouceDemo.UtilityPackage;

import java.awt.AWTException;
import java.awt.Rectangle;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import javax.imageio.ImageIO;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

import com.SouceDemo.BasePackage.Base;

public class Utility extends Base{
	public static FileInputStream fr;
	
	public static String getData(String PropertyFileDataName)  {
		
		try {
			fr = new FileInputStream(new File(System.getProperty("user.dir") + File.separator +"src"+ File.separator + "test" + File.separator + "resources" + File.separator + "config.properties"));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}			//Utility.getData("config.propertiesFilePath") ));			
		Properties prop = new Properties();
		try {
			prop.load(fr);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop.getProperty(PropertyFileDataName);
	}

	public static int stringToInt(String stringDataToInt) {
		int i = Integer.parseInt(stringDataToInt);
		return i;
	}
	
	public static String getExcelStringData(String excelSheetName, int rowValue, int columnValue) throws FileNotFoundException {
		try {
			FileInputStream fr = new FileInputStream(new File(System.getProperty("user.dir") + File.separator + Utility.getData("testData.xlxsFilepath")));		//"src"+ File.separator + "test" + File.separator + "resources" + File.separator + "testData.xlsx"));
		} catch (FileNotFoundException e) {e.printStackTrace();} 
		catch (IOException e) {e.printStackTrace();}			
		
		XSSFWorkbook workbook = new XSSFWorkbook();
		String cellValue = workbook.getSheet(excelSheetName).getRow(rowValue).getCell(columnValue).getStringCellValue();
		return cellValue;
	}
	
	public static boolean getExcelBooleanData(String excelSheetName, int rowValue, int columnValue) throws FileNotFoundException {
		try {
			FileInputStream fr = new FileInputStream(new File(System.getProperty("user.dir") + File.separator + Utility.getData("testData.xlxsFilepath")));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		XSSFWorkbook workbook = new XSSFWorkbook();
		boolean cellValue = workbook.getSheet(excelSheetName).getRow(rowValue).getCell(columnValue).getBooleanCellValue();
		return cellValue;
	}
	
	public static double getExcelNumericData(String excelSheetName, int rowValue, int columnValue) throws FileNotFoundException {
		try {
			FileInputStream fr = new FileInputStream(new File(System.getProperty("user.dir") + File.separator + Utility.getData("testData.xlxsFilepath")));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}	
		XSSFWorkbook workbook = new XSSFWorkbook();
		double cellValue = workbook.getSheet(excelSheetName).getRow(rowValue).getCell(columnValue).getNumericCellValue();
		return cellValue;
	}


	public static void getScreenshot(String screenshotName) {
		TakesScreenshot sc = (TakesScreenshot) driver;
		File sourceFile = sc.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir") + File.separator + "screenshot"+File.separator + screenshotName+timeStamp()+".png");
		try {FileHandler.copy(sourceFile, targetFile);
		} catch (IOException e) {e.printStackTrace();}
	}
	
	public static void getFullScreenshot(String screenshotName) throws IOException {
		try {
			Robot robot = new Robot();
			BufferedImage buffer = robot.createScreenCapture(new Rectangle(Toolkit.getDefaultToolkit().getScreenSize()));
			ImageIO.write(buffer, "png", new File(System.getProperty("user.dir") + File.separator + "screenshot"+File.separator + screenshotName+timeStamp()+".png"));
		} catch (AWTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
			
			
		}
	}
	
	public static String timeStamp() {
		Date d = new Date();
		SimpleDateFormat sdf = new SimpleDateFormat("yy-MM-dd & hh-mm-ss");
		return sdf.format(d);

		
		
		
		 
	}
}

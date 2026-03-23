package com.ExcelDta;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class LoginProp {
	public static String getdata(String key) throws IOException {
		File file= new File("C:\\Users\\hp\\Downloads\\new.properties");
		FileReader fread = new FileReader(file);
		Properties prop = new Properties();
		prop.load(fread);
	return (String)	prop.get(key);
		
	}

}

package common;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.util.Properties;

public class ConfigReader2 {

	public static void main(String[] args) throws Exception {

		Properties properties=new Properties();
		FileInputStream fi=new FileInputStream("C:\\Users\\Administrator\\Documents\\Workspace\\SeleniumWD_VaishaliR\\src\\main\\resources\\config.properties");
        properties.load(fi);
       String value= properties.getProperty("USERNAME");
       System.out.println(value);
	}

}

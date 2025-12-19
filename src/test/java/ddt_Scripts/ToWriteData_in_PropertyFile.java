package ddt_Scripts;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Properties;

public class ToWriteData_in_PropertyFile {

	public static void main(String[] args) throws IOException 
	{
		Properties p = new Properties();
		p.setProperty("url", "https://www.facebook.com/");
		p.setProperty("UN", "Gayatri");
		p.setProperty("pwd", "Harika");
		FileOutputStream fos = new FileOutputStream("./src/test/resources/FB_CommonData.properties");
		p.store(fos, "FB_LoginDetails");
		

	}

}

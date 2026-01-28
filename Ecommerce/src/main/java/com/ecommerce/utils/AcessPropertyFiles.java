package com.ecommerce.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AcessPropertyFiles {
	public Properties prop;
	public AcessPropertyFiles() throws IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/Property file/ConfigureData.properties");
	 prop = new Properties();
	prop.load(fis);
}
	}
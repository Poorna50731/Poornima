package com.ecommerce.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class AccessPropertyFiles {
	public Properties prop;
	public AccessPropertyFiles() throws IOException {
	FileInputStream fis=new FileInputStream("./src/test/resources/PropertyFiles/ConfigData.properties");
	prop=new Properties();
	prop.load(fis);
	
	}
}

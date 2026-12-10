package com.vtiger.generic.fileutility;

import java.io.FileInputStream;
import java.util.Properties;

public class FileUtility {

	public String getDataFromPropertiesFile(String key) throws Throwable {
		try (FileInputStream fis = new FileInputStream("./src/test/resources/commonData.properties")) {
			Properties pObj = new Properties();
			pObj.load(fis);
			return pObj.getProperty(key);
		}
	}
}
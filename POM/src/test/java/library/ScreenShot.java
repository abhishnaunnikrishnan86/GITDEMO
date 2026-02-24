package library;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenShot {

	public static void getscreenshot(WebDriver driver) throws IOException {
		
		//create screenshot folder
		
		File screenshotDir=new File("screenshots");
		if(!screenshotDir.exists())
		{
			screenshotDir.mkdirs();
		}
		
		
		//take screenshot
		
		File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		File dest=new File(screenshotDir, ".png");
		FileUtils.copyFile(src, dest);
	}

}

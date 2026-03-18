//package eod;
//
//import java.time.Duration;
//import java.util.Calendar;
//import java.util.GregorianCalendar;
//import java.util.Iterator;
//import java.util.Set;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.JavascriptExecutor;
//import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.Select;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
//public class Ishine_EOD {
//
//	
//	public static void main(String[] args) throws InterruptedException {
//		// TODO Auto-generated method stub
//
//		String Eid = "vishal.gholap@apmosys.com";
//		String Pass = "Vishal@123";
//		String Pass_Ishine = "Vishal@12345";
//		String intime = "09";
//
//		WebDriver driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(4000));
//		driver.manage().window().maximize();
//
//		driver.get("https://ishine.apmosys.com/#/login");
//		driver.findElement(By.id("username")).sendKeys(Eid);
//		driver.findElement(By.id("userPassword")).sendKeys(Pass_Ishine);
//		WebElement btn = driver.findElement(By.xpath("//button[@type=\"submit\"]"));
//		System.out.println(btn.getText());
//		btn.click();
//
//		JavascriptExecutor js = (JavascriptExecutor) driver;
//		js.executeScript("window.open('https://mail.apmosys.com/webmail/#sign-in','_blank');");
//
//		Set<String> windowHandles = driver.getWindowHandles();
//		Iterator<String> iterator = windowHandles.iterator();
//
//		// Switch to the first window (the main window)
//		String PsrentWindow = iterator.next();
//		driver.switchTo().window(PsrentWindow);
//
//		// Switch to the second window (or any other window/tab)
//		String childWindow = iterator.next();
//		driver.switchTo().window(childWindow);
//
//		Thread.sleep(10000);
//		driver.findElement(By.cssSelector("input[type=\"email\"]")).sendKeys(Eid);
//		driver.findElement(By.xpath("//button[@name=\"next\"]")).click();
//		driver.findElement(By.xpath("//input[@name=\"password\"]")).sendKeys(Pass);
//		driver.findElement(By.xpath("//button[@name=\"next\"]")).click();
//		Thread.sleep(5000);
//
//		driver.switchTo().frame("gui.frm_main.main.mailview#frame");
//
//		Thread.sleep(20000);
//		String msg = driver.findElement(By.xpath("//*[@id=\"iw_webmail_msg_body\"]/div/p")).getText();
//		System.out.println(msg);
//		String[] text = msg.split(" ");
//		String Otp = (text[4]);
//		driver.switchTo().window(PsrentWindow);
//
//		driver.findElement(By.id("userOtp")).sendKeys(Otp);
//		driver.findElement(By.xpath("//button[@type=\"submit\"]")).click();
//
//		JavascriptExecutor jse = (JavascriptExecutor) driver;
//		jse.executeScript("window.scrollBy(0, 800)");
//
//		// Use the WebDriverWait to wait until the element is clickable
//		WebElement applyEOD = wait.until(ExpectedConditions
//				.elementToBeClickable(driver.findElement(By.xpath("//body//div[2]/div[5]/div[3]/p"))));
//		// Now you can perform actions on the clickable element
//		applyEOD.click();
//		WebElement dropdownElement = driver.findElement(By.xpath(
//				"//*[@id=\"timesheetTabContent\"]/div/app-my-timesheet/div[2]/div/div[2]/div[2]/div/div/div/select"));
//		Select dropdown = new Select(dropdownElement);
//		dropdown.selectByValue("Working");
//
//		// Use the WebDriverWait to wait until the element is clickable
//		WebElement startDate = wait
//				.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("officeInTime"))));
//		// Now you can perform actions on the clickable element
//		startDate.click();
//
//		driver.findElement(By.className(".owl-dt-calendar-cell-active")).click();
//		driver.findElement(By.className("owl-dt-timer-input")).clear();
//		driver.findElement(By.className("owl-dt-timer-input")).sendKeys(intime);
//
//		Calendar calendar = new GregorianCalendar();
//		int currentHour = calendar.get(Calendar.HOUR_OF_DAY);
//
//		if (currentHour < 12) {
//			// is currently in the morning (AM)
//			driver.findElement(By.className("owl-dt-control-button-content")).click();
//		} else {
//			// is currently in the morning (AM)
//			driver.findElement(By.className("owl-dt-control-button-content")).click();
//			Thread.sleep(1000);
//			driver.findElement(By.className("owl-dt-control-button-content")).click();
//		}
//		driver.findElement(By.xpath("//span[contains(text(), 'Set')]")).click();
//
//	}
//
//}

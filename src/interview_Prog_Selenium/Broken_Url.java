package interview_Prog_Selenium;
import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

public class Broken_Url {

	public static void main(String[] args) {
	
		/*
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		
		driver.get("https://www.facebook.com/");
	List<WebElement> links=	driver.findElements(By.tagName("a"));
	System.out.println(links.size());
	
	
	for(WebElement url:links) {
		
		String og_url=url.getAttribute("href");
		
		check(og_url);
	}
	
	
	
	driver.quit();
		
		
		*/
	}
	
	public static void check(String Url) {
		try {
			URL url = new URL(Url);
			HttpURLConnection connection = (HttpURLConnection) url.openConnection();
			connection.setRequestMethod("GET");
			connection.connect();
			int responsecode = connection.getResponseCode();
			if (responsecode == 200) {
				System.out.println(url + " is UP ✅");
			} else {
				System.out.println(url + " is DOWN ❌ (Status Code: " + responsecode + ")");
			}
		} catch (Exception e) {
			System.out.println(Url + " is INVALID ❌");
		}

	}
	
	
}

package WebDriver_Arch;

public class AmazonTest {

	static WebDriver driver;

	public static void main(String[] args) {

		// chrome/ff/edge

		// top casting
		// WebDriver driver = new ChromeDriver();

		// ChromeDriver driver = new ChromeDriver();
		
		// FirefoxDriver driver = new FirefoxDriver();
		// EdgeDriver driver = new EdgeDriver();

		// top casting with cross browser logic
		String browser = "edge";

		switch (browser) {
		case "chrome":
			driver = new ChromeDriver();
			break;
		case "firefox":
			driver = new FirefoxDriver();
			break;
		case "edge":
			driver = new EdgeDriver();
			break;
		default:
			System.out.println("invalid browser..");
			break;
		}

		driver.get("https://www.amazon.com");
		String title = driver.getTitle();
		System.out.println(title);
		driver.findElement("search");
		driver.sendKeys("search", "macbook");
		driver.click("search icon");
		driver.quit();
	}

}
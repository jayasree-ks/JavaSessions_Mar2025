package WebDriver_Arch;

public class FirefoxDriver implements WebDriver {
	
	public FirefoxDriver() {
		System.out.println("launch firefox browser");
	}

	@Override
	public void get(String url) {
		System.out.println("launch url " + url);
	}

	@Override
	public String getTitle() {
		return "My Title";
	}

	@Override
	public void findElement(String ele) {
		System.out.println("find the element: " + ele);
	}

	@Override
	public void click(String ele) {
		System.out.println("cicking on element : " + ele);
	}

	@Override
	public void sendKeys(String ele, String value) {
		System.out.println("entering the value in ele: " + ele + " value == " + value);

	}

	@Override
	public void quit() {
		System.out.println("close browser");

	}

}
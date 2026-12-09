package hooks;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeDriverService;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import utilities.TestContext;

public class Hooks {

	private static TestContext context = new TestContext();

	// every machine runs the same layout - override with -Dbrowser.width / -Dbrowser.height
	private static final int WINDOW_WIDTH = Integer.getInteger("browser.width", 1920);
	private static final int WINDOW_HEIGHT = Integer.getInteger("browser.height", 1080);

	public Hooks() {
	}

	@Before
	public void setup() {

		// msedgedriver.exe is taken from the first location that exists
		String[] driverPaths = { System.getProperty("webdriver.edge.driver", ""), "drivers\\msedgedriver.exe",
				"C:\\Users\\swattrip\\Downloads\\edgedriver_win64\\msedgedriver.exe" };

		File driverFile = null;

		for (String path : driverPaths) {
			if (path != null && !path.isEmpty() && new File(path).exists()) {
				driverFile = new File(path);
				break;
			}
		}

		EdgeOptions options = new EdgeOptions();
		options.addArguments("--remote-allow-origins=*");
		// a fixed window keeps the layout identical on every machine - maximised varies with the
		// screen and with Windows display scaling, which changes how many grid columns render
		options.addArguments("--window-size=" + WINDOW_WIDTH + "," + WINDOW_HEIGHT);
		options.addArguments("--force-device-scale-factor=1");
		options.addArguments("--high-dpi-support=1");
		options.addArguments("--disable-extensions");
		options.addArguments("--disable-infobars");
		//options.addArguments("--headless");

		try {
			WebDriver driver;

			if (driverFile != null) {
				System.setProperty("webdriver.edge.driver", driverFile.getAbsolutePath());
				EdgeDriverService service = new EdgeDriverService.Builder().usingDriverExecutable(driverFile).build();
				driver = new EdgeDriver(service, options);
				System.out.println("Using msedgedriver: " + driverFile.getAbsolutePath());
			} else {
				// no local msedgedriver.exe - let Selenium Manager resolve it
				System.out.println("msedgedriver.exe not found locally - using Selenium Manager");
				driver = new EdgeDriver(options);
			}

			// enforce the size again - the command line argument alone is not honoured everywhere
			driver.manage().window().setSize(new Dimension(WINDOW_WIDTH, WINDOW_HEIGHT));
			System.out.println("Browser window: " + driver.manage().window().getSize());

			driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(60));
			driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

			context.setDriver(driver);
			context.setWait(new WebDriverWait(driver, Duration.ofSeconds(60)));
			context.setPageManager(null);

		} catch (Exception e) {
			System.err.println("Failed to launch Edge. Error: " + e.getMessage());
			throw e;
		}
	}

	@After
	public void tearDown() {

		if (context.getDriver() != null)
			//context.getDriver().quit();

			context.setDriver(null);
		context.setWait(null);
		context.setPageManager(null);
	}

	public static TestContext getContext() {
		return context;
	}
}
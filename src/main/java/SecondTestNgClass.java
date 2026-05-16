import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class SecondTestNgClass {
    WebDriver driver;
    @BeforeTest
    public void prepare() throws InterruptedException {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        Thread.sleep(3000);
    }

    @AfterTest
    public void cleanup() {
        driver.quit();
    }

    public void beforeTest() {}
    @Test
    public void openBrowser() {
        System.out.println("Open the browser 2");
        driver.navigate().to("https://www.google.com");
    }

    @Test
    public void signUp() {
        System.out.println("sign up 2");
    }

    @Test
    public void login() {
        System.out.println("Login 2");
    }

    @Test
    public void addToCart() {
        System.out.println("Add items to cart 2");
    }

    @Test
    public void checkout() {
        System.out.println("Checkout 2");
    }

    @Test
    public void logOut() {
        System.out.println("Logging out 2");
    }

    @Test
    public void closeBrowser() {
        System.out.println("Closing browser 2");
    }
}

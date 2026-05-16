import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;

public class FirstTestNgClass {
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
        System.out.println("Open the browser");
    }

    @Test
    public void signUp() {
        System.out.println("sign up");
    }

    @Test
    public void login() {
        System.out.println("Login");
    }

    @Test
    public void addToCart() {
        System.out.println("Add items to cart");
    }

    @Test
    public void checkout() {
        System.out.println("Checkout");
    }

    @Test
    public void logOut() {
        System.out.println("Logging out");
    }

    @Test
    public void closeBrowser() {
        System.out.println("Closing browser");
    }

}

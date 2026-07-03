import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.navigate().to("https://www.gmail.com");
        driver.navigate().to("https://www.google.com");

        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().back();
        driver.navigate().refresh();
    }
}

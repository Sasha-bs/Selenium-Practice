import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TutorialNinjaLogin {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://tutorialsninja.com/demo/");
        driver.findElement(By.xpath("//a[@title='My Account']")).click();
        driver.findElement(By.xpath("//a[@href='https://tutorialsninja.com/demo/index.php?route=account/login']")).click();
        driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("ashabs.bs@outlook.com");
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("test");
        driver.findElement(By.xpath("//input[@value='Login']")).sendKeys(Keys.ENTER);

    }
}

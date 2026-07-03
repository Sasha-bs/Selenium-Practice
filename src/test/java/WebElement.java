import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElement {
    public static void main(String[] args){
        WebDriver driver= new ChromeDriver();
        driver.get("https://sauce-demo.myshopify.com");
        driver.findElement(By.id("customer_register_link")).click();
        driver.findElement(By.xpath("//input [@id='first_name']")).sendKeys("ASHA");
        driver.findElement(By.xpath("//input [@id='last_name']")).sendKeys("BS");
        driver.findElement(By.xpath("//input [@id='email']")).sendKeys("test@test.com");
        driver.findElement(By.xpath("//input [@id='password']")).sendKeys("ASHA");
        driver.findElement(By.xpath("//input [@value='Create']")).click();



    }
}

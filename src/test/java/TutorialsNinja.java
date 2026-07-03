import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class TutorialsNinja {
    public static void main(String[] args){
        WebDriver driver = new ChromeDriver();
        driver.get("https://tutorialsninja.com/demo/");
        driver.findElement(By.xpath("//a[@title='My Account']")).click();
        driver.findElement(By.xpath("//a[@href='https://tutorialsninja.com/demo/index.php?route=account/register']")).click();
        driver.findElement(By.xpath("//input[@id='input-firstname']")).sendKeys("asha");
        driver.findElement(By.xpath("//input[@id='input-lastname']")).sendKeys("asha");
        driver.findElement(By.xpath("//input[@id='input-email']")).sendKeys("ashabs.bs@outlook.com");
        driver.findElement(By.xpath("//input[@id='input-telephone']")).sendKeys("9007890");
        driver.findElement(By.xpath("//input[@id='input-password']")).sendKeys("test");
        driver.findElement(By.xpath("//input[@id='input-confirm']")).sendKeys("test");


       if (driver.findElement(By.xpath("//label[@class='radio-inline'][1]")).isDisplayed());
       System.out.println("IS displayed");

       if (!driver.findElement(By.xpath("//label[@class='radio-inline'][1]")).isSelected());
       driver.findElement(By.xpath("//label[@class='radio-inline'][1]")).click();

        if(!driver.findElement(By.xpath("//label[@class='radio-inline'][2]")).isEnabled());
        driver.findElement(By.xpath("//label[@class='radio-inline'][2]")).click();

        if(!driver.findElement(By.xpath("//input[@name='agree']")).isEnabled());
        driver.findElement(By.xpath("//input[@name='agree']")).click();
        driver.findElement(By.xpath("//input[@value='Continue']")).click();

    }
}

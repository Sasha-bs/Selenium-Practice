import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
//import org.openqa.selenium.ie.InternetExplorerDriver;

public class FirstScript {
    public static void main(String[] args){
        WebDriver driver = new EdgeDriver();
        driver.get("https://www.gmail.com");
        String title = driver.getTitle();
        if(title.equals("Gmail")){
            System.out.println("TITLE CORRECT");
        }
        else {
            System.out.println("INCORRECT TITLE");
        }
        driver.manage().window().maximize();
//driver.quit();
    }
}

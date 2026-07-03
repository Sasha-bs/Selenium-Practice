import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class GetCloseNavigate {
    public static void main(String[] args){
        WebDriver driver= new ChromeDriver();
        driver.get("https://www.gmail.com");
        String TITLE = driver.getTitle();
        String url = driver.getCurrentUrl();
        //String SOURCE = driver.getPageSource();
        System.out.println(url+" "+TITLE+" ");
        driver.close();
    }
}

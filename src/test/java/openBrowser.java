import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class openBrowser {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver();
        driver.get("https://www.samsung.com/in/");
        driver.manage().window().maximize();
        // Click on a link.
        WebElement e1 = driver.findElement(new By.ByPartialLinkText("TV & AV"));
        e1.click();
        String currURL = driver.getCurrentUrl();
        String currTitle = driver.getTitle();
        System.out.println(currURL);
        System.out.println((currTitle));
        //System.out.println(driver.getPageSource()); //retrieval of entire HTML source of the current page as string.
        System.out.println(driver.getWindowHandle());
        driver.navigate().back();
        System.out.println("After Navigating back - "+driver.getTitle());

        //Thread.sleep(2000); //Hard wait
        driver.close(); // closes only the current window.Webdriver session remains active.
        //driver.quit();  // closes all browser windows and ends the WebDriver session.
    }
}

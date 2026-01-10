package demo;

import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.logging.Level;
import io.github.bonigarcia.wdm.WebDriverManager;

public class TestCases {
    ChromeDriver driver;

    public TestCases() {
        System.out.println("Constructor: TestCases");

        WebDriverManager.chromedriver().timeout(30).setup();
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        // Set log level and type
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);

        // Set path for log file
        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "chromedriver.log");

        driver = new ChromeDriver(options);

        // Set browser to maximize and wait
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);

    }

    public void endTest() {
        System.out.println("End Test: TestCases");
        driver.close();
        driver.quit();

    }

    public void testCase01() {
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("============================TestCase01 Starts ========================");
        driver.get("https://www.leetcode.com");
        String url = driver.getCurrentUrl();
        if (url.contains("leetcode")) {
            System.out.println("The URL of the Leetcode homepage contains leetcode");
        } else {
            System.out.println("Url does not contains Leetcode");
        }
         System.out.println("============================TestCase01 Ends ========================");
       
        // WebElement question =
        // wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(),
        // 'View Questions')]")));
        // question.click();
    }

    public void testCase02() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("============================TestCase02 Starts ========================");

        driver.get("https://www.leetcode.com");
        WebElement question = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(), 'View Questions')]")));
        question.click();
        Boolean url = wait.until(ExpectedConditions.urlContains("problemset"));
        System.out.println("URL contains problem set " + "===>" + url);

        for (int i = 1; i < 6; i++) {
            List<WebElement> list = driver.findElements(By.xpath("//div[@class='ellipsis line-clamp-1']"));

            wait.until(ExpectedConditions.urlToBe("https://leetcode.com/problemset/"));
            WebElement ele = list.get(i);
            String firstPage = ele.getText();
            System.out.println(firstPage);
            ele.click();
            WebElement details = wait
                    .until(ExpectedConditions.visibilityOfElementLocated(By.className("font-semibold")));
            String problemDetails = details.getText();
            if (problemDetails.contains(firstPage)) {
                System.out.println("The correct details of the problems are obtained and verified");
            } else {
                System.out.println("Details are not matching");
            }
            driver.navigate().back();

        }
         System.out.println("============================TestCase02 Ends ========================");
       
        

    }

    public void testCase03() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        System.out.println("============================TestCase03 Starts ========================");
        driver.get("https://www.leetcode.com");
        WebElement question = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(), 'View Questions')]")));
        question.click();
        Boolean url = wait.until(ExpectedConditions.urlContains("problemset"));
        WebElement firstProblem = driver.findElement(By.xpath("//div[contains(text() ,'Two Sum')]"));
        firstProblem.click();
        Boolean status = wait.until(ExpectedConditions.urlContains("two-sum"));
        if (status) {
            System.out.println("The URL of the problem contains \"two-sum\"");
        }

         System.out.println("============================TestCase03 Ends ========================");
       
    }

    public void testCase04() {
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
          System.out.println("============================TestCase04 Starts ========================");
        driver.get("https://www.leetcode.com");
        WebElement question = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//p[contains(text(), 'View Questions')]")));
        question.click();
        Boolean url = wait.until(ExpectedConditions.urlContains("problemset"));
        WebElement firstProblem = driver.findElement(By.xpath("//div[contains(text() ,'Two Sum')]"));
        firstProblem.click();
        Boolean status = wait.until(ExpectedConditions.urlContains("two-sum"));
        WebElement submission = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='normal absolute left-0 top-0 whitespace-nowrap font-normal'][normalize-space()='Submissions']")));
        submission.click();
        WebElement regOrLogin = driver.findElement(By.xpath("//a[normalize-space()='Register or Log in']"));
        String reqStatus = regOrLogin.getText();
        if (reqStatus.contains("Register or Log in")) {
            System.out.println("The message \"Register or Login\" is displayed when you click on the submissions tab.");
        }

         System.out.println("============================TestCase04 Ends ========================");
    }

}

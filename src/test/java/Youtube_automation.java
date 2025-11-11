import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import java.time.Duration;

public class Youtube_automation {

    WebDriver driver;
    WebDriverWait wait;
    private final String searchword="Selenium tutorial for beginners";
    private final String necessity="Selenium";

    @BeforeMethod
    public void setup() {
        driver=new ChromeDriver();
        driver.manage().window().maximize();
        wait=new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    @Test
    public void playavideo() throws InterruptedException {
        driver.get("https://www.youtube.com/");
        //KeyBoard Action
        By searchInputLocator = By.xpath("//input[@name='search_query']");
        WebElement searchBox = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInputLocator));
        searchBox.sendKeys(searchword);

        //Click on the search button
        By searchButtonLocator = By.xpath("//button[@title='Search']");
        WebElement searchButton = wait.until(
                ExpectedConditions.elementToBeClickable(searchButtonLocator)
        );
        searchButton.click();

        By firstsearchresult=By.xpath("//span[@class='yt-core-attributed-string yt-core-attributed-string--white-space-pre-wrap']");
        By skipbuttonlocator=By.xpath("//button[@class='ytp-skip-ad-button']");
        WebElement firstvideosearch=wait.until(ExpectedConditions.visibilityOfElementLocated(firstsearchresult));
        String actualtitle= firstvideosearch.getText();

        //Checking the search results produce accurate results
        boolean ithas=actualtitle.toLowerCase().contains(necessity.toLowerCase());
        Assert.assertTrue(ithas,"Wrong! "+searchword+"is not the "+actualtitle);
        System.out.println("Correct! "+actualtitle+" is the expected search result");
        //Playing the video
        firstvideosearch.click();

        try{
            WebDriverWait adWait=new WebDriverWait(driver,Duration.ofSeconds(10));
            WebElement skipButton=wait.until(ExpectedConditions.elementToBeClickable(skipbuttonlocator));
            skipButton.click();
            System.out.println("Ad is skipped");
            Thread.sleep(5000);
        }
        catch(Exception e){
            System.out.println("Ad isn't present");
        }

        //Pausing the video
        By videoelementlocator=By.xpath("//video[@class='video-stream html5-main-video']");
        WebElement videoelement=driver.findElement(videoelementlocator);
        JavascriptExecutor js=(JavascriptExecutor)  driver;
        js.executeScript("arguments[0].pause()",videoelement);
        try{
            Thread.sleep(1000);
        }
        catch(InterruptedException e){
            Thread.currentThread().interrupt();
        }
        boolean isvideopaused=(Boolean) js.executeScript("return arguments[0].paused",videoelement);
        Assert.assertTrue(isvideopaused,"The video is not paused $$$$$$$$$$$$$$$$$");
        System.out.println("Video is paused");
        try {
            Thread.sleep(1000);
        } catch(InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        //To print the title of the video
        By videotitlefinder=By.xpath("//yt-formatted-string[@class='style-scope ytd-watch-metadata']");
        WebElement videotitle=wait.until(ExpectedConditions.visibilityOfElementLocated(videotitlefinder));
        System.out.println("The title of the video is "+videotitle.getText());

        //TO print the views of the video
       By viewcountfinder=By.xpath("//yt-formatted-string[@class='style-scope ytd-watch-info-text']//span[contains(text(),'views')]");
       WebElement viewcount=wait.until(ExpectedConditions.visibilityOfElementLocated(viewcountfinder));
       System.out.println("The view count of the video "+viewcount.getText());



    }
    @AfterTest
    public void tearDown(){
        if(driver!=null) driver.quit();
    }

}

